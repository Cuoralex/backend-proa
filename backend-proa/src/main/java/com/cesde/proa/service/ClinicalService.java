package com.cesde.proa.service;

import com.cesde.proa.model.Intervencion;
import com.cesde.proa.repository.IntervencionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClinicalService {

    private final IntervencionRepository intervencionRepository;

    @Autowired
    public ClinicalService(
            IntervencionRepository intervencionRepository
    ) {
        this.intervencionRepository = intervencionRepository;
    }

    public List<Intervencion> findActiveByPaciente(
            Long pacienteId
    ) {

        return intervencionRepository
                .findByPrescripcionRondaPacienteIdOrderByIdDesc(
                        pacienteId
                );
    }

    public Intervencion save(
            Intervencion intervencion
    ) {

        return intervencionRepository.save(intervencion);
    }
}