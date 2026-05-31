package com.cesde.proa.service;

import com.cesde.proa.model.Intervencion;
import com.cesde.proa.model.Medicamento;
import com.cesde.proa.model.Paciente;
import com.cesde.proa.model.Prescripcion;
import com.cesde.proa.model.RondaProa;
import com.cesde.proa.model.Servicio;

import com.cesde.proa.repository.IntervencionRepository;
import com.cesde.proa.repository.MedicamentoRepository;
import com.cesde.proa.repository.PacienteRepository;
import com.cesde.proa.repository.PrescripcionRepository;
import com.cesde.proa.repository.RondaRepository;
import com.cesde.proa.repository.ServicioRepository;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import java.util.HashMap;
import java.util.Map;

@Service
public class CleaningService {

        @Autowired
        private ServicioRepository servicioRepository;

        @Autowired
        private PacienteRepository pacienteRepository;

        @Autowired
        private RondaRepository rondaRepository;

        @Autowired
        private PrescripcionRepository prescripcionRepository;

        @Autowired
        private MedicamentoRepository medicamentoRepository;

        @Autowired
        private IntervencionRepository intervencionRepository;

        @Transactional
        public Map<String, Object> processAndSave(
                        MultipartFile file) {

                Map<String, Object> response = new HashMap<>();

                int imported = 0;

                int duplicates = 0;

                int filtered = 0;

                try (

                                InputStream input = file.getInputStream();

                                Workbook workbook = new XSSFWorkbook(input);

                ) {

                        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {

                                Sheet sheet = workbook.getSheetAt(i);

                                String sheetName = sheet.getSheetName();

                                LocalDate fechaRonda;

                                try {

                                        fechaRonda = LocalDate.parse(
                                                        sheetName,
                                                        DateTimeFormatter.ofPattern(
                                                                        "dd-MM-yyyy"));

                                } catch (Exception e) {

                                        continue;
                                }

                                for (int rowIndex = 2; rowIndex <= sheet.getLastRowNum(); rowIndex++) {

                                        Row row = sheet.getRow(rowIndex);

                                        if (row == null) {
                                                continue;
                                        }

                                        String servicioNombre = getCellValue(row.getCell(1));

                                        String documento = getCellValue(row.getCell(2));

                                        String nombrePaciente = getCellValue(row.getCell(3));

                                        String medicamentoNombre = getCellValue(row.getCell(4));

                                        String dosis = getCellValue(row.getCell(5));

                                        String frecuencia = getCellValue(row.getCell(7));

                                        boolean empirico = hasX(row.getCell(9));

                                        boolean dirigido = hasX(row.getCell(10));

                                        boolean suspender = hasX(row.getCell(12));

                                        boolean escalar = hasX(row.getCell(13));

                                        boolean desescalar = hasX(row.getCell(14));

                                        boolean ram = hasX(row.getCell(15));

                                        if (documento.isBlank()
                                                        || nombrePaciente.isBlank()) {

                                                filtered++;

                                                continue;
                                        }

                                        Servicio servicio = servicioRepository
                                                        .findByNombreServicio(
                                                                        servicioNombre)
                                                        .orElseGet(() -> {

                                                                Servicio nuevo = new Servicio();

                                                                nuevo.setNombreServicio(
                                                                                servicioNombre);

                                                                return servicioRepository
                                                                                .save(nuevo);
                                                        });

                                        Paciente paciente = pacienteRepository
                                                        .findByDocumento(
                                                                        documento)
                                                        .orElseGet(() -> {

                                                                Paciente nuevo = new Paciente();

                                                                nuevo.setDocumento(
                                                                                documento);

                                                                nuevo.setNombre(
                                                                                nombrePaciente);

                                                                nuevo.setServicio(
                                                                                servicio);

                                                                return pacienteRepository
                                                                                .save(nuevo);
                                                        });

                                        if (paciente == null) {

                                                filtered++;

                                                continue;
                                        }

                                        RondaProa ronda = new RondaProa();

                                        ronda.setFechaRonda(
                                                        fechaRonda);

                                        ronda.setPaciente(
                                                        paciente);

                                        RondaProa rondaGuardada =
                                                rondaRepository.save(ronda);

                                        System.out.println(
                                                "RONDA ID: "
                                                        + rondaGuardada.getId()
                                        );


                                        Medicamento medicamento = medicamentoRepository
                                                        .findByNombre(
                                                                        medicamentoNombre)
                                                        .orElseGet(() -> {

                                                                Medicamento nuevo = new Medicamento();

                                                                nuevo.setNombre(
                                                                                medicamentoNombre);

                                                                return medicamentoRepository
                                                                                .save(nuevo);
                                                        });

                                        Prescripcion prescripcion = new Prescripcion();

                                        prescripcion.setRonda(
                                                        rondaGuardada);

                                        prescripcion.setMedicamento(
                                                        medicamento);

                                        prescripcion.setDosisMg(
                                                        extractNumber(dosis));

                                        Double frecuenciaHoras = extractNumber(frecuencia);

                                        prescripcion.setFrecuenciaHoras(
                                                        frecuenciaHoras != null
                                                                        ? frecuenciaHoras.intValue()
                                                                        : 0);

                                        prescripcion.setTratamientoEmpirico(
                                                        empirico);

                                        prescripcion.setTratamientoDirigido(
                                                        dirigido);

                                        prescripcionRepository.save(
                                                        prescripcion);


                                        ronda.setFechaRonda(
                                                LocalDate.now()
                                        );

                                        ronda.setPaciente(
                                                paciente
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

                                        intervencion.setRonda(
                                                rondaGuardada
                                        );

                                        intervencion.setAjusteDosis(
                                                false
                                        );

                                        intervencion.setReaccionAdversa(
                                                false
                                        );

                                        intervencion.setObservacion(
                                                ""
                                        );

                                        intervencion.setPrescripcion(
                                                prescripcion
                                        );

                                        intervencionRepository.save(
                                                intervencion
                                        );

                                        System.out.println(
                                                "INTERVENCION -> RONDA: "
                                                        + intervencion
                                                                .getRonda()
                                                                .getId()
                                        );

                                        imported++;
                                }
                        }

                        response.put(
                                        "success",
                                        true);

                        response.put(
                                        "message",
                                        "Archivo procesado correctamente");

                        response.put(
                                        "imported",
                                        imported);

                        response.put(
                                        "duplicates",
                                        duplicates);

                        response.put(
                                        "filtered",
                                        filtered);

                        return response;

                } catch (Exception e) {

                        e.printStackTrace();

                        response.put(
                                        "success",
                                        false);

                        response.put(
                                        "message",
                                        e.getMessage());

                        return response;
                }
        
        
        }

        private String getCellValue(
                        Cell cell) {

                if (cell == null) {
                        return "";
                }

                return switch (cell.getCellType()) {

                        case STRING ->
                                cell.getStringCellValue().trim();

                        case NUMERIC ->
                                String.valueOf(
                                                (long) cell.getNumericCellValue());

                        default -> "";
                };
        }

        private boolean hasX(
                        Cell cell) {

                String value = getCellValue(cell);

                return value.equalsIgnoreCase("x");
        }

        private Double extractNumber(
                        String text) {

                try {

                        String clean = text.replaceAll(
                                        "[^0-9.]",
                                        "");

                        if (clean.isBlank()) {
                                return 0.0;
                        }

                        return Double.parseDouble(clean);

                } catch (Exception e) {

                        return 0.0;
                }
        }
}