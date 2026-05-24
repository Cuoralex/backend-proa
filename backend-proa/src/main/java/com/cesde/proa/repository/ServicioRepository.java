package com.cesde.proa.repository;

import com.cesde.proa.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ServicioRepository
        extends JpaRepository<Servicio, Long> {

    Optional<Servicio>
    findByNombreServicio(
            String nombreServicio
    );
}