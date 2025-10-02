package br.dev.edineysilva.projetobansistemaeventos.service;

import br.dev.edineysilva.projetobansistemaeventos.model.Agenda;
import br.dev.edineysilva.projetobansistemaeventos.model.Evento;
import br.dev.edineysilva.projetobansistemaeventos.repository.IAgendaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgendaService {
    private final IAgendaRepository agendaRepository;

    public List<Agenda> findAll() {
        return agendaRepository.findAll();
    }

    public Agenda findById(Long id) {
        return agendaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agenda not found"));
    }

    @Transactional
    public Agenda createAgenda(Agenda agenda) {
        return agendaRepository.save(agenda);
    }

    @Transactional
    public Agenda updateAgenda(Long id, Agenda agenda) {
        Agenda existingAgenda = findById(id);

        existingAgenda.builder()
                .titulo(agenda.getTitulo())
                .descricao(agenda.getDescricao())
                .dataHora(agenda.getDataHora())
                .evento(agenda.getEvento())
                .palestrante(agenda.getPalestrante())
                .build();

        return agendaRepository.save(existingAgenda);
    }

    @Transactional
    public void deleteAgenda(Long id) {
        agendaRepository.deleteById(id);
    }
}
