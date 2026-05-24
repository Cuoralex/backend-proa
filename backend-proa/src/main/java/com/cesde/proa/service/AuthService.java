package com.cesde.proa.service;

import com.cesde.proa.model.Professional;
import com.cesde.proa.repository.ProfessionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final ProfessionalRepository professionalRepository;

    @Autowired
    public AuthService(ProfessionalRepository professionalRepository) {
        this.professionalRepository = professionalRepository;
    }

    public Optional<Professional> authenticate(String documentNumber) {
        return professionalRepository.findByDocumento(documentNumber);
    }

    public Professional register(
        Professional professional
    ) {

        return professionalRepository.save(professional);
    }
}