package br.dev.edineysilva.projetobansistemaeventos.controller;

import br.dev.edineysilva.projetobansistemaeventos.model.Lead;
import br.dev.edineysilva.projetobansistemaeventos.service.LeadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/leads")
public class LeadController {
    private final LeadService leadService;

    @GetMapping("/all")
    public ResponseEntity<List<Lead>> getAllEventos() {
        try {
            return ResponseEntity.ok(leadService.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/expositor/{id}")
    public ResponseEntity<List<Lead>> getLeadsByExpositor(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(leadService.findByExpositor(id));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Lead> getEventoById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(leadService.findById(id));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping()
    public ResponseEntity<Void> createLead(@RequestBody Lead lead) {
        try {
            leadService.createLead(lead);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateEvento(@PathVariable Long id, @RequestBody Lead lead) {
        try {
            leadService.updateLead(id, lead);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvento(@PathVariable Long id) {
        try {
            leadService.deleteLead(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}

