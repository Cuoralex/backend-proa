package com.cesde.proa.controller;

import com.cesde.proa.service.CleaningService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/data")
@CrossOrigin(origins = "http://localhost:5173")
public class DataUploadController {

    private final CleaningService cleaningService;

    @Autowired
    public DataUploadController(
            CleaningService cleaningService
    ) {

        this.cleaningService =
                cleaningService;
    }

    @PostMapping("/upload-atb")
    public ResponseEntity<?> processReport(

            @RequestParam("file")
            MultipartFile file

    ) {

        try {

            Map<String, Object> result =

                    cleaningService
                            .processAndSave(file);

            return ResponseEntity.ok(result);

        } catch (Exception e) {

            return ResponseEntity
                    .status(
                            HttpStatus.INTERNAL_SERVER_ERROR
                    )
                    .body(e.getMessage());
        }
    }
}