package br.dev.edineysilva.projetobansistemaeventos.service;

import br.dev.edineysilva.projetobansistemaeventos.repository.IQrCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QrCodeService {
    private final IQrCodeRepository qrCodeRepository;
}
