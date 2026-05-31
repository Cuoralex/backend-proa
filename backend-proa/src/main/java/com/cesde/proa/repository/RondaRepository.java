package com.cesde.proa.repository;

import com.cesde.proa.model.RondaProa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RondaRepository
        extends JpaRepository<RondaProa, Long> {
}