package com.cesde.proa.controller;

import com.cesde.proa.model.Intervencion;
import com.cesde.proa.service.ClinicalService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rounds")
@CrossOrigin(origins = "http://localhost:5173")
public class ClinicalRoundController {

    @Autowired
    private ClinicalService clinicalService;

    @GetMapping("/patients/{pacienteId}")
    public List<Intervencion> getActivePrescriptions(
            @PathVariable Long pacienteId
    ) {

        return clinicalService
                .findActiveByPaciente(
                        pacienteId
                );
    }

    @GetMapping("/all")
    public List<Map<String, Object>> getAllRounds() {

        return clinicalService.findAll();
    }

    @PostMapping("/intervention")
    public ResponseEntity<?> saveIntervention(
            @RequestBody Intervencion intervention
    ) {

        clinicalService.save(
                intervention
        );

        return ResponseEntity.ok(
                "Intervención registrada exitosamente"
        );
    }
}