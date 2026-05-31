package com.cesde.proa.service;

import com.cesde.proa.model.Intervencion;
import com.cesde.proa.repository.IntervencionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class IndicatorService {

    @Autowired
    private IntervencionRepository intervencionRepository;

    public Map<String, Object> getDashboardData() {

        List<Intervencion> intervenciones =
                intervencionRepository.findAll();

        long adecuados =
                intervenciones.stream()
                        .filter(i -> !i.isSuspender())
                        .count();

        long inadecuados =
                intervenciones.stream()
                        .filter(Intervencion::isSuspender)
                        .count();

        long escalar =
                intervenciones.stream()
                        .filter(Intervencion::isEscalar)
                        .count();

        long desescalar =
                intervenciones.stream()
                        .filter(Intervencion::isDesescalar)
                        .count();

        long ram =
                intervenciones.stream()
                        .filter(Intervencion::isRam)
                        .count();

        long suspender =
                intervenciones.stream()
                        .filter(Intervencion::isSuspender)
                        .count();

        double total =
                adecuados + inadecuados;

        double adecuadoPorcentaje =
                total > 0
                        ? (adecuados * 100.0) / total
                        : 0;

        double inadecuadoPorcentaje =
                total > 0
                        ? (inadecuados * 100.0) / total
                        : 0;

        List<Map<String, Object>> monthlyData =
                List.of(
                        Map.of(
                                "month", "Actual",
                                "adequate", adecuadoPorcentaje,
                                "inadequate", inadecuadoPorcentaje
                        )
                );

        List<Map<String, Object>> interventionTrend =
                List.of(
                        Map.of(
                                "month", "Actual",
                                "desescalar", desescalar,
                                "escalar", escalar,
                                "ram", ram,
                                "suspender", suspender
                        )
                );

        Map<String, List<Intervencion>> grouped =
                intervenciones.stream()
                        .filter(i ->
                                i.getRonda() != null
                                        && i.getRonda().getPaciente() != null
                                        && i.getRonda().getPaciente().getServicio() != null
                        )
                        .collect(
                                Collectors.groupingBy(
                                        i -> i.getRonda()
                                                .getPaciente()
                                                .getServicio()
                                                .getNombreServicio()
                                )
                        );

        List<Map<String, Object>> serviceBreakdown =
                new ArrayList<>();

        for (
                Map.Entry<String, List<Intervencion>> entry
                        : grouped.entrySet()
        ) {

            String servicio =
                    entry.getKey();

            List<Intervencion> lista =
                    entry.getValue();

            long totalServicio =
                    lista.size();

            long adecuadosServicio =
                    lista.stream()
                            .filter(i -> !i.isSuspender())
                            .count();

            long inadecuadosServicio =
                    lista.stream()
                            .filter(Intervencion::isSuspender)
                            .count();

            long intervencionesServicio =
                    lista.stream()
                            .filter(i ->
                                    i.isEscalar()
                                            || i.isDesescalar()
                                            || i.isRam()
                                            || i.isSuspender()
                            )
                            .count();

            double porcentajeAdecuado =
                    totalServicio > 0
                            ? (adecuadosServicio * 100.0)
                            / totalServicio
                            : 0;

            Map<String, Object> row =
                    new HashMap<>();

            row.put(
                    "service",
                    servicio
            );

            row.put(
                    "total",
                    totalServicio
            );

            row.put(
                    "adequate",
                    adecuadosServicio
            );

            row.put(
                    "inadequate",
                    inadecuadosServicio
            );

            row.put(
                    "adequateRate",
                    porcentajeAdecuado
            );

            row.put(
                    "interventions",
                    intervencionesServicio
            );

            serviceBreakdown.add(row);
        }

        List<Map<String, Object>> alerts =
                new ArrayList<>();
        
        if (suspender > 50) {

        alerts.add(
                Map.of(
                "patient",
                "PROA",
                "message",
                suspender +
                " suspensiones registradas",
                "type",
                "critical"
                )
        );
        }

        if (escalar > 0) {

        alerts.add(
                Map.of(
                "patient",
                "PROA",
                "message",
                escalar +
                " intervenciones de escalamiento",
                "type",
                "warning"
                )
        );
        }

        if (desescalar > 0) {

        alerts.add(
                Map.of(
                "patient",
                "PROA",
                "message",
                desescalar +
                " intervenciones de desescalamiento",
                "type",
                "success"
                )
        );
        }

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "monthlyData",
                monthlyData
        );

        response.put(
                "interventionTrend",
                interventionTrend
        );

        response.put(
                "serviceBreakdown",
                serviceBreakdown
        );

        response.put(
        "alerts",
        alerts
        );

        return response;
    }
}