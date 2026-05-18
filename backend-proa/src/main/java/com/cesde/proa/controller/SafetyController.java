package com.cesde.proa.controller;

import com.cesde.proa.service.SafetyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/safety")
@CrossOrigin(origins = "http://localhost:5173")
public class SafetyController {

    @Autowired
    private SafetyService safetyService;

    @GetMapping("/validate-dose")
    public ResponseEntity<Boolean> checkDose(
            @RequestParam Double weight,
            @RequestParam Double doseMg,
            @RequestParam Long drugId) {
        // Lógica para PediatricCalculator.jsx: peso_kg * dosis_maxima_mgkg
        boolean isSafe = safetyService.isDoseSafe(weight, doseMg, drugId);
        return ResponseEntity.ok(isSafe);
    }
}