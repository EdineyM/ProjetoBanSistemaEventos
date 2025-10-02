package br.dev.edineysilva.projetobansistemaeventos.controller;

import br.dev.edineysilva.projetobansistemaeventos.model.Participante;
import br.dev.edineysilva.projetobansistemaeventos.service.EventoService;
import br.dev.edineysilva.projetobansistemaeventos.service.ParticipanteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/participantes")
public class ParticipanteController {
    private final ParticipanteService participanteService;

    @GetMapping("/all")
    public ResponseEntity<List<Participante>> getAllEventos() {
        try {
            return ResponseEntity.ok(participanteService.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Participante> getEventoById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(participanteService.findById(id));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping()
    public ResponseEntity<Void> createEvento(@RequestBody Participante participante) {
        try {
            participanteService.createParticipante(participante);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateEvento(@PathVariable Long id, @RequestBody Participante participante) {
        try {
            participanteService.updateParticipante(id, participante);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvento(@PathVariable Long id) {
        try {
            participanteService.deleteParticipante(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}

