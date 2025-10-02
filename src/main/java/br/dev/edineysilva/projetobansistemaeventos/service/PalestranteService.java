package br.dev.edineysilva.projetobansistemaeventos.service;

import br.dev.edineysilva.projetobansistemaeventos.model.Evento;
import br.dev.edineysilva.projetobansistemaeventos.model.Palestrante;
import br.dev.edineysilva.projetobansistemaeventos.model.QrCode;
import br.dev.edineysilva.projetobansistemaeventos.repository.IPalestranteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PalestranteService {
    private final IPalestranteRepository palestranteRepository;
    private final EventoService eventoService;
    private final QrCodeService qrCodeService;

    public List<Palestrante> findAll() {
        return palestranteRepository.findAll();
    }

    public Palestrante findById(Long id) {
        return palestranteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Palestrante not found"));
    }

    public void createPalestrante(Palestrante palestrante) {
        Evento evento = eventoService.findById(palestrante.getEvento().getId());
        QrCode qrCode = QrCode.builder()
                .codigo(qrCodeService.createQrCode())
                .build();

        qrCode = qrCodeService.createQrCode(qrCode);
        palestrante.setQrCode(qrCode);
        palestranteRepository.save(palestrante);
    }

    public void updatePalestrante(Long id, Palestrante palestrante) {
        Palestrante palestranteExisting = palestranteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Palestrante not found"));

        palestranteExisting.builder()
                .nome(palestrante.getNome())
                .biografia(palestrante.getBiografia())
                .email(palestrante.getEmail())
                .build();

        palestranteRepository.save(palestranteExisting);
    }

    public void deletePalestrante(Long id) {
        palestranteRepository.deleteById(id);
    }
}
