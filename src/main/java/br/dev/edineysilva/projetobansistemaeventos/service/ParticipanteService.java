package br.dev.edineysilva.projetobansistemaeventos.service;

import br.dev.edineysilva.projetobansistemaeventos.model.Participante;
import br.dev.edineysilva.projetobansistemaeventos.repository.IParticipanteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParticipanteService {
    private final IParticipanteRepository participanteRepository;

    public List<Participante> findAll() {
        return participanteRepository.findAll();
    }

    public Participante findById(Long id) {
        return participanteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Participante not found"));
    }

    public void createParticipante(Participante participante) {
        participanteRepository.save(participante);
    }

    public void updateParticipante(Long id, Participante participante) {
        Participante participanteExisting = participanteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Participante not found"));

        participanteExisting.builder()
                .nome(participante.getNome())
                .email(participante.getEmail())
                .telefone(participante.getTelefone())
                .build();

        participanteRepository.save(participanteExisting);
    }

    public void deleteParticipante(Long id) {
        participanteRepository.deleteById(id);
    }
}
