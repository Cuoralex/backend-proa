package com.cesde.proa.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "diagnosticos")
public class Diagnostico {

    @Id
    @Column(name = "codigo_cie10")
    private String codigoCie10;

    private String descripcion;

    @Column(name = "categoria_proa")
    private String categoriaProa;
}