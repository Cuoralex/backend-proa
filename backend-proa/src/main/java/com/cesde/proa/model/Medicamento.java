package com.cesde.proa.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "medicamentos")
public class Medicamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_medicamento")
    private Long id;

    private String nombre;

    private String presentacion;

    private Boolean restringido;

    @Column(name = "dosis_maxima_mgkg")
    private Double dosisMaximaMgKg;

    @Column(name = "dosis_maxima_absoluta")
    private Double dosisMaximaAbsoluta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_clasificacion")
    private ClasificacionAntibiotico clasificacion;
}