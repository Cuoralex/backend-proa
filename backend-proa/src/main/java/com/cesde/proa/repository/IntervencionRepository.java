package com.cesde.proa.repository;

import com.cesde.proa.model.Intervencion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IntervencionRepository
        extends JpaRepository<Intervencion, Long> {

    List<Intervencion>
    findByPrescripcionRondaPacienteIdOrderByIdDesc(Long pacienteId);
}