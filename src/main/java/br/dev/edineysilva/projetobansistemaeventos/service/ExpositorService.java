package br.dev.edineysilva.projetobansistemaeventos.service;

import br.dev.edineysilva.projetobansistemaeventos.model.Evento;
import br.dev.edineysilva.projetobansistemaeventos.model.Expositor;
import br.dev.edineysilva.projetobansistemaeventos.model.QrCode;
import br.dev.edineysilva.projetobansistemaeventos.repository.IExpositorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpositorService {
    private final IExpositorRepository expositorRepository;
    private final EventoService eventoService;
    private final QrCodeService qrCodeService;

    public List<Expositor> findAll() {
        return expositorRepository.findAll();
    }

    public Expositor findById(Long id) {
        return expositorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expositor not found"));
    }

    @Transactional
    public void createExpositor(Expositor expositor) {
        Evento evento = eventoService.findById(expositor.getEvento().getId());
        QrCode qrCode = QrCode.builder()
                .codigo(qrCodeService.createQrCode())
                .build();

        qrCode = qrCodeService.createQrCode(qrCode);
        expositor.setQrCode(qrCode);
        expositorRepository.save(expositor);
    }

    public void updateExpositor(Long id, Expositor expositor) {
        Expositor expositorExisting = expositorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expositor not found"));

        expositorExisting.builder()
                .nome(expositor.getNome())
                .empresa(expositor.getEmpresa())
                .contato(expositor.getContato())
                .build();

        expositorRepository.save(expositorExisting);
    }

    public void deleteExpositor(Long id) {
        expositorRepository.deleteById(id);
    }
}
