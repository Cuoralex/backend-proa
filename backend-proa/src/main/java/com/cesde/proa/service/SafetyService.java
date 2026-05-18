package com.cesde.proa.service;

import com.cesde.proa.model.Medicamento;
import com.cesde.proa.repository.MedicamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SafetyService {

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    public boolean isDoseSafe(Double weight, Double doseMg, Long drugId) {
        Medicamento drug = medicamentoRepository.findById(drugId)
                .orElseThrow(() -> new RuntimeException("Medicamento no encontrado"));

        // Lógica PROA: peso_kg * dosis_maxima_mgkg
        double maxCalculated = weight * drug.getDosisMaximaMgKg();

        // Validar que no exceda la dosis_maxima_absoluta
        double limit = Math.min(maxCalculated, drug.getDosisMaximaAbsoluta());

        return doseMg <= limit;
    }
}