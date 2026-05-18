package com.cesde.proa.repository;

import com.cesde.proa.model.Medicamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MedicamentoRepository extends JpaRepository<Medicamento, Long> {
    // Recupera la lista de medicamentos según su estado de restricción
    List<Medicamento> findByRestringidoTrue();
}