package br.dev.edineysilva.projetobansistemaeventos.repository;

import br.dev.edineysilva.projetobansistemaeventos.model.Lead;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ILeadRepository extends JpaRepository<Lead, Long> {
    List<Lead> findByExpositorId(Long id);
}
