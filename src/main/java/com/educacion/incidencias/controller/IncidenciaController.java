package com.educacion.incidencias.controller;

import com.educacion.incidencias.entity.Incidencia;
import com.educacion.incidencias.service.IncidenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/incidencias")
public class IncidenciaController {

    @Autowired
    private IncidenciaService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Incidencia crear(@RequestBody Incidencia inc) {
        return service.crear(inc);
    }

    @GetMapping("/{id}")
    public Incidencia obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @GetMapping
    public List<Incidencia> listar() {
        return service.listar();
    }

    @GetMapping("/paginado")
    public Page<Incidencia> listarPaginado(
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String orden) {

        Pageable p = PageRequest.of(pagina, size, Sort.by(orden).descending());
        return service.listarPaginado(p);
    }

    @GetMapping("/buscar")
    public Page<Incidencia> buscar(
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String prioridad,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int size) {

        Pageable p = PageRequest.of(pagina, size);
        return service.buscar(estado, categoria, prioridad, desde, hasta, p);
    }

    @PutMapping("/{id}")
    public Incidencia actualizar(@PathVariable Long id, @RequestBody Incidencia inc) {
        return service.actualizar(id, inc);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}