package br.dev.edineysilva.projetobansistemaeventos.service;

import br.dev.edineysilva.projetobansistemaeventos.model.Agenda;
import br.dev.edineysilva.projetobansistemaeventos.model.Evento;
import br.dev.edineysilva.projetobansistemaeventos.repository.IAgendaRepository;
import br.dev.edineysilva.projetobansistemaeventos.repository.IEventoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventoService {
    private final IEventoRepository eventoRepository;
    private final AgendaService agendaService;

    public List<Evento> findAll() {
        return eventoRepository.findAll();
    }

    public Evento findById(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento not found"));
    }

    @Transactional
    public Evento createEvento(Evento evento) {
        evento = eventoRepository.save(evento);
        evento.getAgenda().setEvento(evento);
        evento.setAgenda(agendaService.createAgenda(evento.getAgenda()));
        return eventoRepository.save(evento);
    }

    @Transactional
    public void updateEvento(Long id, Evento evento) {
        Evento EventoExisting = eventoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento not found"));

        EventoExisting.builder()
                .nome(evento.getNome())
                .agenda(evento.getAgenda())
                .local(evento.getLocal())
                .descricao(evento.getDescricao())
                .organizador(evento.getOrganizador())
                .contato(evento.getContato())
                .build();

        eventoRepository.save(EventoExisting);
    }

    @Transactional
    public void deleteEvento(Long id) {
        eventoRepository.deleteById(id);
    }
}
