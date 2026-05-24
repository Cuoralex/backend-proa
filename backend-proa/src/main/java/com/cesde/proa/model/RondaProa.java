package com.cesde.proa.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "rondas_proa")
public class RondaProa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ronda")
    private Long id;

    @Column(name = "fecha_ronda")
    private LocalDate fechaRonda;

    @ManyToOne
    @JoinColumn(name = "id_paciente")
    private Paciente paciente;
}