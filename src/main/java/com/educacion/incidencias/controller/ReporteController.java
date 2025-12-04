package com.educacion.incidencias.controller;

import com.educacion.incidencias.service.ReporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    @Autowired
    private ReporteService service;

    @GetMapping("/estadisticas")
    public Map<String, Object> estadisticas() {
        return service.estadisticas();
    }

    @GetMapping("/detalle")
    public List<Map<String, Object>> detalle() {
        return service.detalle();
    }

    @GetMapping("/top-categorias")
    public List<Map<String, Object>> topCategorias(@RequestParam(defaultValue = "5") int limite) {
        return service.topCategorias(limite);
    }
}