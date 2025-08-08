package com.darwinruiz.edujspapp.repositories;

import com.darwinruiz.edujspapp.models.Carrera;

import java.util.ArrayList;
import java.util.List;

public class CarreraRepositorio {
    private static final List<Carrera> carreras = new ArrayList<>();
    private static int secuenciaId = 1;

    public CarreraRepositorio() {
        if (carreras.isEmpty()) {
            inicializarDatos();
        }
    }

    private void inicializarDatos() {
        carreras.add(new Carrera(secuenciaId++, "Ingeniería en Sistemas", "SIS01", "Ingeniería", "Pregrado",
                List.of("Presencial", "Virtual"), true, "Carrera orientada a software y sistemas."));
        carreras.add(new Carrera(secuenciaId++, "Arquitectura", "ARQ02", "Arquitectura", "Pregrado",
                List.of("Presencial"), true, "Diseño y construcción de edificios."));
    }

    public List<Carrera> listar() {
        return carreras;
    }

    public void agregar(Carrera carrera) {
        carrera.setId(secuenciaId++);
        carreras.add(carrera);
    }

    public Carrera buscarPorId(int id) {
        for (Carrera c : carreras) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    public void actualizar(Carrera carrera) {
        Carrera existente = buscarPorId(carrera.getId());
        if (existente != null) {
            existente.setNombre(carrera.getNombre());
            existente.setCodigo(carrera.getCodigo());
            existente.setFacultad(carrera.getFacultad());
            existente.setNivel(carrera.getNivel());
            existente.setModalidades(carrera.getModalidades());
            existente.setEstadoActiva(carrera.isEstadoActiva());
            existente.setDescripcion(carrera.getDescripcion());
        }
    }

    public void eliminar(int id) {
        carreras.removeIf(c -> c.getId() == id);
    }
}
