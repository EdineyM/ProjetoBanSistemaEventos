package br.dev.edineysilva.projetobansistemaeventos.controller;

import br.dev.edineysilva.projetobansistemaeventos.model.Evento;
import br.dev.edineysilva.projetobansistemaeventos.service.EventoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/eventos")
public class EventoController {
    private final EventoService eventoService;

    @GetMapping("/all")
    public ResponseEntity<List<Evento>> getAllEventos() {
        try {
            return ResponseEntity.ok(eventoService.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Evento> getEventoById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(eventoService.findById(id));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping()
    public ResponseEntity createEvento(@RequestBody Evento evento) {
        try {
            eventoService.createEvento(evento);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity updateEvento(@PathVariable Long id, @RequestBody Evento evento) {
        try {
            eventoService.updateEvento(id, evento);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvento(@PathVariable Long id) {
        try {
            eventoService.deleteEvento(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}

