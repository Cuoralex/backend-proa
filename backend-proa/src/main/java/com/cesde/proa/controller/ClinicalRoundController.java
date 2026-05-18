package com.cesde.proa.controller;

import com.cesde.proa.model.Intervencion;
import com.cesde.proa.service.ClinicalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/rounds")
@CrossOrigin(origins = "http://localhost:5173")
public class ClinicalRoundController {

    @Autowired
    private ClinicalService clinicalService;

    @GetMapping("/patients/{serviceId}")
    public List<Intervencion> getActivePrescriptions(@PathVariable Long serviceId) {
        // HU08: Visualización de Gastos/Datos mediante listado dinámico mapeando objetos
        return clinicalService.findActiveByPaciente(serviceId);
    }

    @PostMapping("/intervention")
    public ResponseEntity<?> saveIntervention(@RequestBody Intervencion intervention) {
        // Registra: suspender, escalar, desescalar o ajuste_dosis (HU09)
        clinicalService.save(intervention);
        return ResponseEntity.ok("Intervención registrada exitosamente");
    }
}