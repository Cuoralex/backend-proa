package com.cesde.proa.controller;

import com.cesde.proa.service.CleaningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/data")
@CrossOrigin(origins = "http://localhost:5173")
public class DataUploadController {

    @Autowired
    private CleaningService cleaningService;

    @PostMapping("/upload-atb")
    public ResponseEntity<?> processReport(@RequestParam("file") MultipartFile file) {
        // Ejecuta el "Paso a Paso" de limpieza: filtra tópicos y duplicados (HU09)
        boolean success = cleaningService.processAndSave(file);
        if (success) {
            return ResponseEntity.ok("Reporte ATB procesado y limpiado correctamente");
        } else {
            return ResponseEntity.badRequest().body("Error al procesar el archivo. Verifique el formato.");
        }
    }
}