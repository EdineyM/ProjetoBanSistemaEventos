package br.dev.edineysilva.projetobansistemaeventos.controller;

import br.dev.edineysilva.projetobansistemaeventos.model.Participante;
import br.dev.edineysilva.projetobansistemaeventos.model.QrCode;
import br.dev.edineysilva.projetobansistemaeventos.service.QrCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/qrcodes")
public class QrCodeController {
    private final QrCodeService qrCodeService;

    @GetMapping("/all")
    public ResponseEntity<List<QrCode>> getAllEventos() {
        try {
            return ResponseEntity.ok(qrCodeService.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<QrCode> getEventoById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(qrCodeService.findById(id));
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

