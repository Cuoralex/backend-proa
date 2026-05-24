package com.cesde.proa.repository;

import com.cesde.proa.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PacienteRepository
        extends JpaRepository<Paciente, Long> {

    Optional<Paciente>
    findByDocumento(
            String documento
    );
}