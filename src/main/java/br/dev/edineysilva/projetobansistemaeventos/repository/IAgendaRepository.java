package br.dev.edineysilva.projetobansistemaeventos.repository;

import br.dev.edineysilva.projetobansistemaeventos.model.Agenda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAgendaRepository extends JpaRepository<Agenda, Long> {
}
