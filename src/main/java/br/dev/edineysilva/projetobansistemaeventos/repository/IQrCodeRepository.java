package br.dev.edineysilva.projetobansistemaeventos.repository;

import br.dev.edineysilva.projetobansistemaeventos.model.QrCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IQrCodeRepository extends JpaRepository<QrCode, Long> {
}
