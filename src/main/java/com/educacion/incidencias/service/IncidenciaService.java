package com.educacion.incidencias.service;

import com.educacion.incidencias.entity.Incidencia;
import com.educacion.incidencias.repository.IncidenciaRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class IncidenciaService {

    @Autowired
    private IncidenciaRepo repo;

    public Incidencia crear(Incidencia inc) {
        return repo.save(inc);
    }

    public Incidencia obtener(Long id) {
        return repo.findById(id)
                .filter(i -> i.isActivo())
                .orElseThrow(() -> new RuntimeException("No encontrada"));
    }

    public List<Incidencia> listar() {
        return repo.findByActivoTrue();
    }

    public Page<Incidencia> listarPaginado(Pageable p) {
        return repo.findByActivoTrue(p);
    }

    public Incidencia actualizar(Long id, Incidencia datos) {
        Incidencia inc = obtener(id);

        if (datos.getTitulo() != null) {
            inc.setTitulo(datos.getTitulo());
        }
        if (datos.getDescripcion() != null) {
            inc.setDescripcion(datos.getDescripcion());
        }
        if (datos.getCategoria() != null) {
            inc.setCategoria(datos.getCategoria());
        }
        if (datos.getPrioridad() != null) {
            inc.setPrioridad(datos.getPrioridad());
        }
        if (datos.getEstado() != null) {
            inc.setEstado(datos.getEstado());
            if (datos.getEstado().equals("RESUELTA") || datos.getEstado().equals("CERRADA")) {
                inc.setFechaResolucion(LocalDateTime.now());
            }
        }
        if (datos.getAsignadoA() != null) {
            inc.setAsignadoA(datos.getAsignadoA());
        }
        if (datos.getUbicacion() != null) {
            inc.setUbicacion(datos.getUbicacion());
        }

        return repo.save(inc);
    }

    public void eliminar(Long id) {
        Incidencia inc = obtener(id);
        inc.setActivo(false);
        repo.save(inc);
    }

    public Page<Incidencia> buscar(String estado, String categoria, String prioridad,
                                   LocalDateTime desde, LocalDateTime hasta, Pageable p) {
        return repo.buscar(estado, categoria, prioridad, desde, hasta, p);
    }
}