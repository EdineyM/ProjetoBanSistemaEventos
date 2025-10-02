package br.dev.edineysilva.projetobansistemaeventos.service;

import br.dev.edineysilva.projetobansistemaeventos.model.Participante;
import br.dev.edineysilva.projetobansistemaeventos.model.QrCode;
import br.dev.edineysilva.projetobansistemaeventos.repository.IQrCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.apache.commons.lang3.RandomStringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QrCodeService {
    private final IQrCodeRepository qrCodeRepository;

    public QrCode findById(Long id) {
        return qrCodeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("QrCode not found"));
    }

    public List<QrCode> findAll() {
        return qrCodeRepository.findAll();
    }

    public void deleteQrCode(Long id) {
        qrCodeRepository.deleteById(id);
    }

    public String createQrCode() {
        return RandomStringUtils.randomAlphanumeric(20);
    }

    public QrCode createQrCode(QrCode code) {
        return qrCodeRepository.save(code);
    }
}
