package com.cesde.proa.repository;

import com.cesde.proa.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    // Permite validar que el documento coincida con un usuario existente [cite: 17]
    Optional<Paciente> findByDocumento(String documento);
}