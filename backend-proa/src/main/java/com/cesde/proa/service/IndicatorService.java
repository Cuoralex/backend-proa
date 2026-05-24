package com.cesde.proa.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class IndicatorService {

    @PersistenceContext
    private EntityManager entityManager;

    public Map<String, Object> getDashboardData() {

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "monthlyData",
                getUsoEmpiricoVsDirigido()
        );

        response.put(
                "interventionTrend",
                getIntervenciones()
        );

        response.put(
                "serviceBreakdown",
                getServicios()
        );

        return response;
    }

    private List<Map<String, Object>>
    getUsoEmpiricoVsDirigido() {

        String sql = """

            SELECT
                'Prescripciones' AS mes,

                SUM(
                    CASE
                        WHEN tratamiento_empirico = 1
                        THEN 1
                        ELSE 0
                    END
                ) AS adecuado,

                SUM(
                    CASE
                        WHEN tratamiento_dirigido = 1
                        THEN 1
                        ELSE 0
                    END
                ) AS inadecuado

            FROM prescripciones

        """;

        Query query =
                entityManager.createNativeQuery(sql);

        @SuppressWarnings("unchecked")
        List<Object[]> rows =
                query.getResultList();

        List<Map<String, Object>> result =
                new ArrayList<>();

        for (Object[] row : rows) {

            Map<String, Object> item =
                    new HashMap<>();

            item.put(
                    "mes",
                    row[0].toString()
            );

            item.put(
                    "adecuado",
                    row[1] != null
                            ? ((Number) row[1]).doubleValue()
                            : 0
            );

            item.put(
                    "inadecuado",
                    row[2] != null
                            ? ((Number) row[2]).doubleValue()
                            : 0
            );

            result.add(item);
        }

        return result;
    }
        
    private List<Map<String, Object>>
    getIntervenciones() {

    List<Map<String, Object>> result =
            new ArrayList<>();

    Map<String, Object> item =
            new HashMap<>();

    item.put("mes", "Actual");

    item.put("desescalar", 0);

    item.put("suspender", 0);

    item.put("escalar", 0);

    item.put("ram", 0);

    result.add(item);

    return result;
}
    
    private List<Map<String, Object>>
    getServicios() {

        String sql = """

            SELECT

                s.nombre_servicio,

                COUNT(p.id_prescripcion) AS total,

                SUM(
                    CASE
                        WHEN p.tratamiento_empirico = 1
                        THEN 1
                        ELSE 0
                    END
                ) AS adecuado,

                SUM(
                    CASE
                        WHEN p.tratamiento_dirigido = 1
                        THEN 1
                        ELSE 0
                    END
                ) AS inadecuado

            FROM prescripciones p

            INNER JOIN rondas_proa r
                ON p.id_ronda = r.id_ronda

            INNER JOIN pacientes pa
                ON r.id_paciente = pa.id_paciente

            INNER JOIN servicios s
                ON pa.id_servicio = s.id_servicio

            GROUP BY s.nombre_servicio

        """;

        Query query =
                entityManager.createNativeQuery(sql);

        @SuppressWarnings("unchecked")
        List<Object[]> rows =
                query.getResultList();

        List<Map<String, Object>> result =
                new ArrayList<>();

        for (Object[] row : rows) {

            Map<String, Object> item =
                    new HashMap<>();

            item.put(
                    "servicio",
                    row[0].toString()
            );

            item.put(
                    "total",
                    row[1] != null
                            ? ((Number) row[1]).intValue()
                            : 0
            );

            item.put(
                    "adecuado",
                    row[2] != null
                            ? ((Number) row[2]).intValue()
                            : 0
            );

            item.put(
                    "inadecuado",
                    row[3] != null
                            ? ((Number) row[3]).intValue()
                            : 0
            );

            item.put(
                    "intervenciones",
                    0
            );

            result.add(item);
        }

        return result;
    }

}