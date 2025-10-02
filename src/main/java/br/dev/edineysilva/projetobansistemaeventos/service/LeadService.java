package br.dev.edineysilva.projetobansistemaeventos.service;

import br.dev.edineysilva.projetobansistemaeventos.model.Lead;
import br.dev.edineysilva.projetobansistemaeventos.repository.ILeadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeadService {
    private final ILeadRepository leadRepository;

    public List<Lead> findAll() {
        return leadRepository.findAll();
    }

    public Lead findById(Long id) {
        return leadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lead not found"));
    }

    public void createLead(Lead lead) {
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
}
