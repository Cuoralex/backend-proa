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

    @Column(name = "ajuste_dosis")
    private boolean ajusteDosis;

    @Column(name = "reaccion_adversa")
    private boolean reaccionAdversa;

    @Column(name = "observacion")
    private String observacion;

    @ManyToOne
    @JoinColumn(
            name = "id_ronda",
            nullable = false
    )
    private RondaProa ronda;

    @ManyToOne
    @JoinColumn(
            name = "id_prescripcion",
            nullable = false
    )
    private Prescripcion prescripcion;
}