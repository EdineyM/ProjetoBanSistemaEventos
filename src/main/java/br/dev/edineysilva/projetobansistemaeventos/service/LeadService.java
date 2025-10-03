package br.dev.edineysilva.projetobansistemaeventos.service;

import br.dev.edineysilva.projetobansistemaeventos.model.Evento;
import br.dev.edineysilva.projetobansistemaeventos.model.Expositor;
import br.dev.edineysilva.projetobansistemaeventos.model.Lead;
import br.dev.edineysilva.projetobansistemaeventos.model.Participante;
import br.dev.edineysilva.projetobansistemaeventos.repository.ILeadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeadService {
    private final ILeadRepository leadRepository;
    private final ParticipanteService participanteService;
    private final ExpositorService expositorService;
    private final EventoService eventoService;

    public List<Lead> findAll() {
        return leadRepository.findAll();
    }

    public Lead findById(Long id) {
        return leadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lead not found"));
    }

    public void createLead(Lead lead) {
        Evento evento = eventoService.findById(lead.getEvento().getId());
        Participante participante = participanteService.findById(lead.getParticipante().getId());
        Expositor expositor = expositorService.findById(lead.getExpositor().getId());

        leadRepository.save(lead);
    }

    public void updateLead(Long id, Lead lead) {
        Lead leadExisting = leadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lead not found"));

        leadExisting.builder()
                .participante(lead.getParticipante())
                .expositor(lead.getExpositor())
                .build();

        leadRepository.save(leadExisting);
    }

    public void deleteLead(Long id) {
        leadRepository.deleteById(id);
    }

    public List<Lead> findByExpositor(Long id) {
        return leadRepository.findByExpositorId(id);
    }
}
