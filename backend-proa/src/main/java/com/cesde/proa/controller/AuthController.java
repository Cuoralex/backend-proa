package com.cesde.proa.controller; // Asegúrate de que el paquete coincida con tu ruta física

import com.cesde.proa.model.Professional;
import com.cesde.proa.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody String documentNumber) {
        // HU06: Validar que el documento coincida con un usuario existente
        Optional<Professional> professional = authService.authenticate(documentNumber);

        if (professional.isPresent()) {
            // Si tiene éxito, habilitar el acceso a las áreas privadas [cite: 18]
            return ResponseEntity.ok(professional.get());
        } else {
            // Feedback visual en caso de error según estándares CESDE [cite: 58]
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Documento no autorizado");
        }
    }
}