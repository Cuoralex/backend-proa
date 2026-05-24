package com.cesde.proa.repository;

import com.cesde.proa.model.Prescripcion;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface PrescripcionRepository
        extends JpaRepository<Prescripcion, Long> {

    @Query(value = """

        SELECT
            DATENAME(MONTH, fecha_prescripcion) AS mes,

            SUM(
                CASE
                    WHEN estado = 'ADECUADO'
                    THEN 1
                    ELSE 0
                END
            ) * 100.0 / COUNT(*) AS adecuado,

            SUM(
                CASE
                    WHEN estado = 'INADECUADO'
                    THEN 1
                    ELSE 0
                END
            ) * 100.0 / COUNT(*) AS inadecuado

        FROM prescripciones

        GROUP BY MONTH(fecha_prescripcion),
                 DATENAME(MONTH, fecha_prescripcion)

        ORDER BY MONTH(fecha_prescripcion)

    """, nativeQuery = true)
    List<Map<String, Object>> getMonthlyIndicators();

    @Query(value = """

        SELECT
            DATENAME(MONTH, fecha_intervencion) AS mes,

            SUM(
                CASE
                    WHEN tipo_intervencion = 'Suspender'
                    THEN 1
                    ELSE 0
                END
            ) AS suspender,

            SUM(
                CASE
                    WHEN tipo_intervencion = 'Desescalar'
                    THEN 1
                    ELSE 0
                END
            ) AS desescalar,

            SUM(
                CASE
                    WHEN tipo_intervencion = 'Escalar'
                    THEN 1
                    ELSE 0
                END
            ) AS escalar,

            SUM(
                CASE
                    WHEN tipo_intervencion = 'RAM'
                    THEN 1
                    ELSE 0
                END
            ) AS ram

        FROM intervenciones_proa

        GROUP BY MONTH(fecha_intervencion),
                 DATENAME(MONTH, fecha_intervencion)

        ORDER BY MONTH(fecha_intervencion)

    """, nativeQuery = true)
    List<Map<String, Object>> getInterventionTrend();

    @Query(value = """

        SELECT

            s.nombre_servicio AS servicio,

            COUNT(*) AS total,

            SUM(
                CASE
                    WHEN p.estado = 'ADECUADO'
                    THEN 1
                    ELSE 0
                END
            ) AS adecuado,

            SUM(
                CASE
                    WHEN p.estado = 'INADECUADO'
                    THEN 1
                    ELSE 0
                END
            ) AS inadecuado,

            COUNT(i.id_intervencion) AS intervenciones

        FROM prescripciones p

        INNER JOIN pacientes pa
            ON p.id_paciente = pa.id

        INNER JOIN servicios s
            ON pa.id_servicio = s.id_servicio

        LEFT JOIN intervenciones_proa i
            ON p.id_prescripcion = i.id_prescripcion

        GROUP BY s.nombre_servicio

    """, nativeQuery = true)
    List<Map<String, Object>> getServiceBreakdown();
}

