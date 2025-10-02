package br.dev.edineysilva.projetobansistemaeventos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Table(name = "qr_codes")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class QrCode implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigo;

    private String descricao;

    private Participante participante;
}
