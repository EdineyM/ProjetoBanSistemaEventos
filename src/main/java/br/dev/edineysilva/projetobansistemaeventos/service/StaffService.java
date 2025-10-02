package br.dev.edineysilva.projetobansistemaeventos.service;

import br.dev.edineysilva.projetobansistemaeventos.model.Evento;
import br.dev.edineysilva.projetobansistemaeventos.model.QrCode;
import br.dev.edineysilva.projetobansistemaeventos.model.Staff;
import br.dev.edineysilva.projetobansistemaeventos.repository.IStaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StaffService {
    private final IStaffRepository staffRepository;
    private final EventoService eventoService;
    private final QrCodeService qrCodeService;

    public List<Staff> findAll() {
        return staffRepository.findAll();
    }

    public Staff findById(Long id) {
        return staffRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff not found"));
    }

    public void createStaff(Staff staff) {
        Evento evento = eventoService.findById(staff.getEvento().getId());
        QrCode qrCode = QrCode.builder()
                .codigo(qrCodeService.createQrCode())
                .build();

        qrCode = qrCodeService.createQrCode(qrCode);
        staff.setQrCode(qrCode);
        staffRepository.save(staff);
    }

    public void updateStaff(Long id, Staff staff) {
        Staff existingStaff = findById(id);

        existingStaff.builder()
                .nome(staff.getNome())
                .funcao(staff.getFuncao())
                .contato(staff.getContato())
                .build();

        staffRepository.save(existingStaff);
    }

    public void deteteStaff(Long id) {
        staffRepository.deleteById(id);
    }
}
