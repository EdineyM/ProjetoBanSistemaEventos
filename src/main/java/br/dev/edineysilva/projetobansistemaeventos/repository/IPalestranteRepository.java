package br.dev.edineysilva.projetobansistemaeventos.repository;

import br.dev.edineysilva.projetobansistemaeventos.model.Palestrante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPalestranteRepository extends JpaRepository<Palestrante, Long> {
}
