package com.cesde.proa.controller;

import com.cesde.proa.service.IndicatorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/indicators")
@CrossOrigin(origins = "http://localhost:5173")
public class IndicatorController {

    @Autowired
    private IndicatorService indicatorService;

    @GetMapping("/dashboard")
    public Map<String, Object> dashboard() {

        return indicatorService
                .getDashboardData();
    }
}