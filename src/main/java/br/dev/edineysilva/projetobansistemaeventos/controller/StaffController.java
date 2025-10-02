package br.dev.edineysilva.projetobansistemaeventos.controller;

import br.dev.edineysilva.projetobansistemaeventos.model.Staff;
import br.dev.edineysilva.projetobansistemaeventos.service.EventoService;
import br.dev.edineysilva.projetobansistemaeventos.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/staffs")
public class StaffController {
    private final StaffService staffService;

    @GetMapping("/all")
    public ResponseEntity<Staff> getAllEventos() {
        try {
            return ResponseEntity.ok(new Staff());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Staff> getEventoById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(new Staff());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping()
    public ResponseEntity<Staff> createEvento(@RequestBody Staff evento) {
        try {
            return ResponseEntity.ok(new Staff());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Staff> updateEvento(@PathVariable Long id, @RequestBody Staff evento) {
        try {
            return ResponseEntity.ok(new Staff());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvento(@PathVariable Long id) {
        try {
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}

