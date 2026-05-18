package com.cesde.proa.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "dosis_pediatrica")
public class DosisPediatrica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_dosis")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_medicamento")
    private Medicamento medicamento;

    @Column(name = "dosis_mgkg")
    private Double dosisMgkg;

    @Column(name = "dosis_maxima")
    private Double dosisMaxima;

    @Column(name = "frecuencia_horas")
    private Integer frecuenciaHoras;

    @Column(name = "edad_min_dias")
    private Integer edadMinDias;
}