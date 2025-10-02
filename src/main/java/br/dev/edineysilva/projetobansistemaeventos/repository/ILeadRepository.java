package br.dev.edineysilva.projetobansistemaeventos.repository;

import br.dev.edineysilva.projetobansistemaeventos.model.Lead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ILeadRepository extends JpaRepository<Lead, Long> {
}
