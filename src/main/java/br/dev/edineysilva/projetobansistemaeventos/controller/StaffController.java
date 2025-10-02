package br.dev.edineysilva.projetobansistemaeventos.controller;

import br.dev.edineysilva.projetobansistemaeventos.model.Staff;
import br.dev.edineysilva.projetobansistemaeventos.service.EventoService;
import br.dev.edineysilva.projetobansistemaeventos.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/staffs")
public class StaffController {
    private final StaffService staffService;

    @GetMapping("/all")
    public ResponseEntity<List<Staff>> getAllEventos() {
        try {
            return ResponseEntity.ok(staffService.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Staff> getEventoById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(staffService.findById(id));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping()
    public ResponseEntity<Staff> createEvento(@RequestBody Staff staff) {
        try {
            staffService.createStaff(staff);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Staff> updateEvento(@PathVariable Long id, @RequestBody Staff staff) {
        try {
            staffService.updateStaff(id, staff);
            return ResponseEntity.ok().build();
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

