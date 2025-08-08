package com.darwinruiz.edujspapp.repositories;

import com.darwinruiz.edujspapp.models.Profesor;

import java.util.ArrayList;
import java.util.List;

public class ProfesorRepositorio {
    private static final List<Profesor> profesores = new ArrayList<>();
    private static int secuenciaId = 1;

    public ProfesorRepositorio() {
        if (profesores.isEmpty()) {
            inicializarDatos();
        }
    }

    private void inicializarDatos() {
        profesores.add(new Profesor(
                secuenciaId++,
                "Juan Pérez",
                "juan.perez@example.com",
                "Masculino",
                true,
                "Matemática",
                List.of("Álgebra", "Estadística"),
                "Profesor con amplia experiencia",
                "2020-03-01"
        ));
        profesores.add(new Profesor(
                secuenciaId++,
                "María López",
                "maria.lopez@example.com",
                "Femenino",
                false,
                "Informática",
                List.of("Programación", "Bases de Datos"),
                "",
                "2021-09-15"
        ));
    }

    public List<Profesor> listar() {
        return profesores;
    }

    public void agregar(Profesor profesor) {
        profesor.setId(secuenciaId++);
        profesores.add(profesor);
    }

    public Profesor buscarPorId(int id) {
        for (Profesor p : profesores) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public void actualizar(Profesor profesor) {
        Profesor existente = buscarPorId(profesor.getId());
        if (existente != null) {
            existente.setNombre(profesor.getNombre());
            existente.setEmail(profesor.getEmail());
            existente.setGenero(profesor.getGenero());
            existente.setTiempoCompleto(profesor.isTiempoCompleto());
            existente.setEspecialidad(profesor.getEspecialidad());
            existente.setCursosAsignados(profesor.getCursosAsignados());
            existente.setObservaciones(profesor.getObservaciones());
            existente.setFechaIngreso(profesor.getFechaIngreso());
        }
    }

    public void eliminar(int id) {
        profesores.removeIf(p -> p.getId() == id);
    }
}
