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
}

