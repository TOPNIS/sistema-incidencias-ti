package com.educacion.incidencias.repository;

import com.educacion.incidencias.entity.Incidencia;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.List;

public interface IncidenciaRepo extends JpaRepository<Incidencia, Long> {

    List<Incidencia> findByActivoTrue();

    Page<Incidencia> findByActivoTrue(Pageable p);

    @Query("SELECT i FROM Incidencia i WHERE i.activo = true " +
            "AND (:estado IS NULL OR i.estado = :estado) " +
            "AND (:categoria IS NULL OR i.categoria = :categoria) " +
            "AND (:prioridad IS NULL OR i.prioridad = :prioridad) " +
            "AND (:desde IS NULL OR i.fechaCreacion >= :desde) " +
            "AND (:hasta IS NULL OR i.fechaCreacion <= :hasta)")
    Page<Incidencia> buscar(String estado, String categoria, String prioridad,
                            LocalDateTime desde, LocalDateTime hasta, Pageable p);
}