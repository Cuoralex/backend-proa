package com.cesde.proa.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class CleaningService {

    public boolean processAndSave(MultipartFile file) {
        // Lógica de limpieza obligatoria:
        // 1. Filtrar medicamentos no sistémicos (eliminar tópicos, óticos y cremas)
        // 2. Suprimir duplicados por paciente + medicamento + fecha
        // 3. Validar campos obligatorios antes de insertar en DB

        if (file.isEmpty()) return false;

        try {
            // Aquí iría la lógica con Apache POI o OpenCSV
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}