package com.cesde.proa.repository;

import com.cesde.proa.model.Intervencion;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IntervencionRepository
        extends JpaRepository<Intervencion, Long> {

    List<Intervencion>
    findByRonda_Paciente_IdOrderByIdDesc(
            Long pacienteId
    );

    @Query("""
        SELECT i
        FROM Intervencion i
        JOIN FETCH i.ronda r
        JOIN FETCH r.paciente p
        JOIN FETCH p.servicio
        JOIN FETCH i.prescripcion pr
        JOIN FETCH pr.medicamento
    """)
    List<Intervencion> findAllComplete();
}