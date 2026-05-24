package com.cesde.proa.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "intervenciones_proa")
public class Intervencion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_intervencion")
    private Long id;

    private boolean escalar;

    private boolean desescalar;

    private boolean suspender;

    private boolean ram;

    @ManyToOne
    @JoinColumn(name = "id_ronda")
    private RondaProa ronda;
}