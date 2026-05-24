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
    public ResponseEntity<?> login(
            @RequestBody Professional request
    ) {

        Optional<Professional> professional =
                authService.authenticate(
                        request.getDocumento()
                );

        if (professional.isPresent()) {

            return ResponseEntity.ok(
                    professional.get()
            );

        } else {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Documento no autorizado");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody Professional professional
    ) {

        Professional saved =
                authService.register(professional);

        return ResponseEntity.ok(saved);
    }
}