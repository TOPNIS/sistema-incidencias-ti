package com.educacion.incidencias.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReporteService {

    @Autowired
    private JdbcTemplate jdbc;

    public Map<String, Object> estadisticas() {
        Map<String, Object> stats = new HashMap<>();

        String sqlTotal = "SELECT COUNT(*) FROM INCIDENCIA WHERE ACTIVO = true";
        stats.put("total", jdbc.queryForObject(sqlTotal, Long.class));

        String sqlAbiertas = "SELECT COUNT(*) FROM INCIDENCIA WHERE ACTIVO = true AND ESTADO = 'ABIERTA'";
        stats.put("abiertas", jdbc.queryForObject(sqlAbiertas, Long.class));

        String sqlEnProceso = "SELECT COUNT(*) FROM INCIDENCIA WHERE ACTIVO = true AND ESTADO = 'EN_PROCESO'";
        stats.put("enProceso", jdbc.queryForObject(sqlEnProceso, Long.class));

        String sqlResueltas = "SELECT COUNT(*) FROM INCIDENCIA WHERE ACTIVO = true AND ESTADO = 'RESUELTA'";
        stats.put("resueltas", jdbc.queryForObject(sqlResueltas, Long.class));

        return stats;
    }

    public List<Map<String, Object>> detalle() {
        String sql = "SELECT ID, TITULO, DESCRIPCION, CATEGORIA, PRIORIDAD, ESTADO, " +
                "REPORTADO_POR, ASIGNADOA, UBICACION, FECHA_CREACION " +
                "FROM INCIDENCIA WHERE ACTIVO = true ORDER BY FECHA_CREACION DESC";
        return jdbc.queryForList(sql);
    }

    public List<Map<String, Object>> topCategorias(int limite) {
        String sql = "SELECT CATEGORIA, COUNT(*) as TOTAL " +
                "FROM INCIDENCIA WHERE ACTIVO = true " +
                "GROUP BY CATEGORIA ORDER BY TOTAL DESC LIMIT ?";
        return jdbc.queryForList(sql, limite);
    }
}