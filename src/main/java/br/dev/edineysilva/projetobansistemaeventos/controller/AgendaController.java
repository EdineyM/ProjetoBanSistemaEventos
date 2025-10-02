package br.dev.edineysilva.projetobansistemaeventos.controller;

import br.dev.edineysilva.projetobansistemaeventos.model.Agenda;
import br.dev.edineysilva.projetobansistemaeventos.service.AgendaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/agendas")
public class AgendaController {
    private final AgendaService agendaService;

    @GetMapping("/all")
    public ResponseEntity<List<Agenda>> getAllAgendas() {
        try {
            return ResponseEntity.ok(agendaService.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Agenda> getAgendaById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(agendaService.findById(id));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping()
    public ResponseEntity<Agenda> createAgenda(@RequestBody Agenda agenda) {
        try {
            return ResponseEntity.ok(agendaService.createAgenda(agenda));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Agenda> updateAgenda(@PathVariable Long id, @RequestBody Agenda agenda) {
        try {
            return ResponseEntity.ok(agendaService.updateAgenda(id, agenda));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgenda(@PathVariable Long id) {
        try {
            agendaService.deleteAgenda(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}

