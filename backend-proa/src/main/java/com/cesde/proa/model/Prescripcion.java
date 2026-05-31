package com.cesde.proa.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "prescripciones")
public class Prescripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prescripcion")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ronda")
    private RondaProa ronda;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_medicamento")
    private Medicamento medicamento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "codigo_cie10")
    private Diagnostico diagnostico;

    @Column(name = "dosis_mg")
    private Double dosisMg;

    @Column(name = "frecuencia_horas")
    private Integer frecuenciaHoras;

    @Column(name = "tratamiento_empirico")
    private Boolean tratamientoEmpirico;

    @Column(name = "tratamiento_dirigido")
    private Boolean tratamientoDirigido;

    public Object getDosis() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getDosis'");
    }
}