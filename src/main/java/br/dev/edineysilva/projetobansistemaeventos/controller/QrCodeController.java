package br.dev.edineysilva.projetobansistemaeventos.controller;

import br.dev.edineysilva.projetobansistemaeventos.model.QrCode;
import br.dev.edineysilva.projetobansistemaeventos.service.QrCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/qrcodes")
public class QrCodeController {
    private final QrCodeService qrCodeService;

    @GetMapping("/all")
    public ResponseEntity<QrCode> getAllEventos() {
        try {
            return ResponseEntity.ok(new QrCode());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<QrCode> getEventoById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(new QrCode());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping()
    public ResponseEntity<QrCode> createEvento(@RequestBody QrCode evento) {
        try {
            return ResponseEntity.ok(new QrCode());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<QrCode> updateEvento(@PathVariable Long id, @RequestBody QrCode evento) {
        try {
            return ResponseEntity.ok(new QrCode());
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

