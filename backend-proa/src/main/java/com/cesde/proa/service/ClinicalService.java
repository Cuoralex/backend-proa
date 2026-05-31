package com.cesde.proa.service;

import com.cesde.proa.model.Intervencion;
import com.cesde.proa.model.Paciente;
import com.cesde.proa.model.Prescripcion;
import com.cesde.proa.model.RondaProa;

import com.cesde.proa.repository.IntervencionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ClinicalService {

    private final IntervencionRepository intervencionRepository;

    @Autowired
    public ClinicalService(
            IntervencionRepository intervencionRepository
    ) {

        this.intervencionRepository =
                intervencionRepository;
    }

    public List<Map<String, Object>> findAll() {

        List<Intervencion> intervenciones =
                intervencionRepository.findAll();

        List<Map<String, Object>> response =
                new ArrayList<>();

        for (
                Intervencion i : intervenciones
        ) {

            try {

                Map<String, Object> row =
                        new HashMap<>();

                String servicio =
                        "Sin servicio";

                String nombre =
                        "Sin nombre";

                String medicamento =
                        "Sin medicamento";

                String dosis =
                        "-";

                String frecuencia =
                        "-";

                RondaProa ronda =
                        i.getRonda();

                if (ronda != null) {

                    Paciente paciente =
                            ronda.getPaciente();

                    if (paciente != null) {

                        if (
                                paciente.getServicio()
                                        != null
                        ) {

                            servicio =
                                    paciente
                                            .getServicio()
                                            .getNombreServicio();
                        }

                        if (
                                paciente.getNombre()
                                        != null
                        )
                        {

                            nombre =
                                    paciente
                                            .getNombre();
                        }
                    }
                }

                Prescripcion p =
                        i.getPrescripcion();

                if (p != null) {

                    if (
                            p.getMedicamento()
                                    != null
                    ) {

                        medicamento =
                                p.getMedicamento()
                                        .getNombre();
                    }

                    if (
                            p.getDosisMg()
                                    != null
                    ) {

                        dosis =
                                p.getDosisMg()
                                        .toString();
                    }

                    if (
                            p.getFrecuenciaHoras()
                                    != null
                    ) {

                        frecuencia =
                                p.getFrecuenciaHoras()
                                        + "h";
                    }
                }

                row.put(
                        "id",
                        i.getId()
                );

                row.put(
                        "servicio",
                        servicio
                );

                row.put(
                        "nombre",
                        nombre
                );

                row.put(
                        "medicamento",
                        medicamento
                );

                row.put(
                        "dosis",
                        dosis
                );

                row.put(
                        "frecuencia",
                        frecuencia
                );

                row.put(
                        "suspender",
                        i.isSuspender()
                );

                row.put(
                        "desescalar",
                        i.isDesescalar()
                );

                row.put(
                        "ram",
                        i.isRam()
                );

                row.put(
                        "escalar",
                        i.isEscalar()
                );

                response.add(row);

            } catch (Exception e) {

                e.printStackTrace();
            }
        }

        return response;
    }

    public List<Intervencion> findActiveByPaciente(
            Long pacienteId
    ) {

        return intervencionRepository
                .findByRonda_Paciente_IdOrderByIdDesc(
                        pacienteId
                );
    }

    public Intervencion save(
            Intervencion intervencion
    ) {

        return intervencionRepository
                .save(intervencion);
    }
}