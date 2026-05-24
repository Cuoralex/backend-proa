package com.cesde.proa.repository;

import com.cesde.proa.model.Medicamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MedicamentoRepository
        extends JpaRepository<Medicamento, Long> {

    Optional<Medicamento>
    findByNombre(
            String nombre
    );
}