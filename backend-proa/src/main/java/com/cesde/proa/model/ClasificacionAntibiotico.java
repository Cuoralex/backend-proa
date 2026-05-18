package com.cesde.proa.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "clasificacion_antibioticos")
public class ClasificacionAntibiotico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_clasificacion")
    private Long id;

    private String nombre;

    private String descripcion;
}