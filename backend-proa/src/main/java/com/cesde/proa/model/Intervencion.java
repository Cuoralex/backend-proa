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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_prescripcion")
    private Prescripcion prescripcion;

    private Boolean suspender;

    private Boolean escalar;

    private Boolean desescalar;

    @Column(name = "ajuste_dosis")
    private Boolean ajusteDosis;

    @Column(name = "reaccion_adversa")
    private Boolean reaccionAdversa;

    private String observacion;
}