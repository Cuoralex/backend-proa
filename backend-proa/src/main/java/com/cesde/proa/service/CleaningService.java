package com.cesde.proa.service;

import com.cesde.proa.model.*;
import com.cesde.proa.repository.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class CleaningService {

    @Autowired
    private ServicioRepository servicioRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private RondaProaRepository rondaRepository;

    @Autowired
    private PrescripcionRepository prescripcionRepository;

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    public Map<String, Object> processAndSave(
            MultipartFile file
    ) {

        try (

            InputStream input =
                    file.getInputStream();

            Workbook workbook =
                    new XSSFWorkbook(input);

        ) {

            for (
                    int i = 0;
                    i < workbook.getNumberOfSheets();
                    i++
            ) {

                Sheet sheet =
                        workbook.getSheetAt(i);

                String sheetName =
                        sheet.getSheetName();

                LocalDate fechaRonda;

                try {

                    fechaRonda =
                            LocalDate.parse(
                                    sheetName,
                                    DateTimeFormatter.ofPattern(
                                            "dd-MM-yyyy"
                                    )
                            );

                } catch (Exception e) {

                    continue;
                }

                RondaProa ronda =
                        new RondaProa();

                ronda.setFechaRonda(
                        fechaRonda
                );

                ronda =
                        rondaRepository.save(
                                ronda
                        );

                for (
                        int rowIndex = 2;
                        rowIndex <= sheet.getLastRowNum();
                        rowIndex++
                ) {

                    Row row =
                            sheet.getRow(rowIndex);

                    if (row == null) {
                        continue;
                    }

                    String servicioNombre =
                            getCellValue(row.getCell(1));

                    String documento =
                            getCellValue(row.getCell(2));

                    String nombrePaciente =
                            getCellValue(row.getCell(3));

                    String medicamentoNombre =
                            getCellValue(row.getCell(4));

                    String dosis =
                            getCellValue(row.getCell(5));

                    String frecuencia =
                            getCellValue(row.getCell(7));

                    boolean empirico =
                            hasX(row.getCell(9));

                    boolean dirigido =
                            hasX(row.getCell(10));

                    boolean suspender =
                            hasX(row.getCell(12));

                    boolean escalar =
                            hasX(row.getCell(13));

                    boolean desescalar =
                            hasX(row.getCell(14));

                    boolean ram =
                            hasX(row.getCell(15));

                    if (
                            documento.isBlank()
                                    || nombrePaciente.isBlank()
                    ) {
                        continue;
                    }

                    Servicio servicio =
                            servicioRepository
                                    .findByNombreServicio(
                                            servicioNombre
                                    )
                                    .orElseGet(() -> {

                                        Servicio nuevo =
                                                new Servicio();

                                        nuevo.setNombreServicio(
                                                servicioNombre
                                        );

                                        return servicioRepository
                                                .save(nuevo);
                                    });

                    Paciente paciente =
                            pacienteRepository
                                    .findByDocumento(
                                            documento
                                    )
                                    .orElseGet(() -> {

                                        Paciente nuevo =
                                                new Paciente();

                                        nuevo.setDocumento(
                                                documento
                                        );

                                        nuevo.setNombre(
                                                nombrePaciente
                                        );

                                        nuevo.setServicio(
                                                servicio
                                        );

                                        return pacienteRepository
                                                .save(nuevo);
                                    });

                    ronda.setPaciente(
                            paciente
                    );

                    ronda =
                            rondaRepository.save(
                                    ronda
                            );

                    Medicamento medicamento =
                            medicamentoRepository
                                    .findByNombre(
                                            medicamentoNombre
                                    )
                                    .orElseGet(() -> {

                                        Medicamento nuevo =
                                                new Medicamento();

                                        nuevo.setNombre(
                                                medicamentoNombre
                                        );

                                        return medicamentoRepository
                                                .save(nuevo);
                                    });

                    Prescripcion prescripcion =
                            new Prescripcion();

                    prescripcion.setRonda(
                            ronda
                    );

                    prescripcion.setMedicamento(
                            medicamento
                    );

                    prescripcion.setDosisMg(
                            extractNumber(dosis)
                    );

                    prescripcion.setFrecuenciaHoras(
                            extractNumber(frecuencia)
                                    .intValue()
                    );

                    prescripcion.setTratamientoEmpirico(
                            empirico
                    );

                    prescripcion.setTratamientoDirigido(
                            dirigido
                    );

                    prescripcionRepository.save(
                            prescripcion
                    );

                    Intervencion intervencion =
                            new Intervencion();

                    intervencion.setEscalar(
                            escalar
                    );

                    intervencion.setDesescalar(
                            desescalar
                    );

                    intervencion.setSuspender(
                            suspender
                    );

                    intervencion.setRam(
                            ram
                    );
                }
            }

                Map<String, Object> response =
                        new HashMap<>();

                response.put(
                        "success",
                        true
                );

                response.put(
                        "message",
                        "Archivo procesado correctamente"
                );

                return response;

        } catch (Exception e) {

            e.printStackTrace();

                Map<String, Object> response =
                        new HashMap<>();

                response.put(
                        "success",
                        false
                );

                response.put(
                        "message",
                        e.getMessage()
                );

                return response;
        }
    }

    private String getCellValue(
            Cell cell
    ) {

        if (cell == null) {
            return "";
        }

        return switch (
                cell.getCellType()
        ) {

            case STRING ->
                    cell.getStringCellValue().trim();

            case NUMERIC ->
                    String.valueOf(
                            (long) cell.getNumericCellValue()
                    );

            default -> "";
        };
    }

    private boolean hasX(
            Cell cell
    ) {

        String value =
                getCellValue(cell);

        return value.equalsIgnoreCase("x");
    }

    private Double extractNumber(
            String text
    ) {

        try {

            String clean =
                    text.replaceAll(
                            "[^0-9.]",
                            ""
                    );

            if (clean.isBlank()) {
                return 0.0;
            }

            return Double.parseDouble(clean);

        } catch (Exception e) {

            return 0.0;
        }
    }
}