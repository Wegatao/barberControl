package com.example.barberbook.pro.main.back.services;

import com.example.barberbook.pro.main.back.dtos.agendamento.AgendamentoRequestDTO;
import com.example.barberbook.pro.main.back.dtos.agendamento.AgendamentoResponseDTO;
import com.example.barberbook.pro.main.back.enums.StatusAgendamento;
import com.example.barberbook.pro.main.back.models.*;
import com.example.barberbook.pro.main.back.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AgendamentoService {

    @Autowired private AgendamentoRepository agendamentoRepository;
    @Autowired private ClienteRepository clienteRepository;
    @Autowired private ProfissionalRepository profissionalRepository;
    @Autowired private ServicoRepository servicoRepository;

    public AgendamentoResponseDTO agendar(AgendamentoRequestDTO dto) {
        // 1. Busca as entidades
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        
        Profissional profissional = profissionalRepository.findById(dto.getProfissionalId())
                .orElseThrow(() -> new RuntimeException("Profissional não encontrado"));
        
        Servico servico = servicoRepository.findById(dto.getServicoId())
                .orElseThrow(() -> new RuntimeException("Serviço não encontrado"));

        // 2. Calcula o intervalo do novo agendamento
        LocalDateTime inicio = dto.getDataHoraInicio();
        LocalDateTime fim = inicio.plusMinutes(servico.getDuracaoMinutos());

        // 3. Validação de conflito: Verifica se existe algum agendamento do mesmo 
        // profissional que sobreponha o intervalo [inicio, fim]
        List<Agendamento> conflitos = agendamentoRepository
                .findByProfissionalIdAndDataHoraInicioLessThanAndDataHoraFimGreaterThan(
                        profissional.getId(), fim, inicio);

        if (!conflitos.isEmpty()) {
            throw new RuntimeException("O profissional já possui um agendamento neste horário!");
        }

        // 4. Cria e salva o objeto Agendamento
        Agendamento agendamento = new Agendamento();
        agendamento.setCliente(cliente);
        agendamento.setProfissional(profissional);
        agendamento.setServico(servico);
        agendamento.setDataHoraInicio(inicio);
        agendamento.setDataHoraFim(fim);
        agendamento.setStatus(StatusAgendamento.PENDENTE);

        Agendamento salvo = agendamentoRepository.save(agendamento);

        return converterParaResponse(salvo);
    }

    private AgendamentoResponseDTO converterParaResponse(Agendamento agendamento) {
        AgendamentoResponseDTO response = new AgendamentoResponseDTO();
        response.setId(agendamento.getId());
        response.setNomeCliente(agendamento.getCliente().getUsuario().getNome());
        response.setNomeProfissional(agendamento.getProfissional().getUsuario().getNome());
        response.setNomeServico(agendamento.getServico().getNome());
        response.setDataHoraInicio(agendamento.getDataHoraInicio());
        response.setDataHoraFim(agendamento.getDataHoraFim());
        response.setStatus(agendamento.getStatus());
        return response;
    }

    // ... métodos anteriores (agendar, etc)

    public List<AgendamentoResponseDTO> listarPorProfissional(Long profissionalId) {
        return agendamentoRepository.findByProfissionalId(profissionalId)
                .stream()
                .map(this::converterParaResponse)
                .collect(Collectors.toList());
    }

    public AgendamentoResponseDTO atualizarStatus(Long id, String status) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));
        
        // Define o Enum (garanta que o status enviado seja igual ao nome do seu Enum)
        agendamento.setStatus(StatusAgendamento.valueOf(status.toUpperCase()));
        
        return converterParaResponse(agendamentoRepository.save(agendamento));
    }
}