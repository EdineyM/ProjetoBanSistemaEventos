package br.dev.edineysilva.projetobansistemaeventos.controller;

import br.dev.edineysilva.projetobansistemaeventos.model.Expositor;
import br.dev.edineysilva.projetobansistemaeventos.service.ExpositorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/expositores")
public class ExpositorController {
    private final ExpositorService expositorService;

    @GetMapping("/all")
    public ResponseEntity<List<Expositor>> getAllEventos() {
        try {
            return ResponseEntity.ok(expositorService.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Expositor> getEventoById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(expositorService.findById(id));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping()
    public ResponseEntity<Void> createEvento(@RequestBody Expositor expositor) {
        try {
            expositorService.createExpositor(expositor);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateEvento(@PathVariable Long id, @RequestBody Expositor expositor) {
        try {
            expositorService.updateExpositor(id, expositor);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvento(@PathVariable Long id) {
        try {
            expositorService.deleteExpositor(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}

