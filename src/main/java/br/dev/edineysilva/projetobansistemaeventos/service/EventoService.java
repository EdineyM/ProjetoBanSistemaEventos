package br.dev.edineysilva.projetobansistemaeventos.service;

import br.dev.edineysilva.projetobansistemaeventos.model.Evento;
import br.dev.edineysilva.projetobansistemaeventos.repository.IEventoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventoService {
    private final IEventoRepository eventoRepository;

    public List<Evento> findAll() {
        return eventoRepository.getAll();
    }

    public Evento findById(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento not found"));;
    }

    @Transactional
    public void createEvento(Evento evento) {
        eventoRepository.save(evento);
    }

    @Transactional
    public void updateEvento(Long id, Evento evento) {
        Evento EventoExisting = eventoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento not found"));

        EventoExisting.builder()
                .nome(evento.getNome())
                .data(evento.getData())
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
