package br.dev.edineysilva.projetobansistemaeventos.controller;

import br.dev.edineysilva.projetobansistemaeventos.model.Palestrante;
import br.dev.edineysilva.projetobansistemaeventos.service.PalestranteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/paslestrantes")
public class PalestranteController {
    private final PalestranteService palestranteService;

    @GetMapping("/all")
    public ResponseEntity<List<Palestrante>> getAllEventos() {
        try {
            return ResponseEntity.ok(palestranteService.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Palestrante> getEventoById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(palestranteService.findById(id));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping()
    public ResponseEntity<Void> createEvento(@RequestBody Palestrante palestrante) {
        try {
            palestranteService.createPalestrante(palestrante);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateEvento(@PathVariable Long id, @RequestBody Palestrante palestrante) {
        try {
            palestranteService.updatePalestrante(id, palestrante);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvento(@PathVariable Long id) {
        try {
            palestranteService.deletePalestrante(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}

