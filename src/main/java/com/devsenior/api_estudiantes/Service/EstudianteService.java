package com.devsenior.api_estudiantes.Service;

import java.util.ArrayList;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.devsenior.api_estudiantes.Model.Estudiante;

@Service
public class EstudianteService {

    private final List<Estudiante> estudiantes = new ArrayList<>();

    private final AtomicLong contadorId = new AtomicLong(); // AtomicLong para generar IDs únicos de manera automatica

    public EstudianteService() {
        // Agregar algunos estudiantes de ejemplo
        estudiantes.add(new Estudiante(1L, "Juan Pérez", "juan.perez@example.com", "Ingeniería de Sistemas"));
        estudiantes.add(new Estudiante(2L, "María García", "maria.garcia@example.com", "Medicina"));
        contadorId.set(3L);
    }

    public List<Estudiante> ListarEstudiantes() {
        return Collections.unmodifiableList(estudiantes); // Devolver una lista inmodificable para evitar modificaciones
                                                          // externas
    }

    public Optional<Estudiante> BuscarEstudiantePorEmail(String email) {
        return estudiantes.stream()

                .filter(estudiante -> estudiante.getEmail().equalsIgnoreCase(email))// equalsIgnoreCase para comparar
                                                                                    // sin importar mayúsculas o
                                                                                    // minúsculas
                .findFirst();
    }

    public Estudiante IncribirEstudiante(Estudiante estudiante) {
        if (estudiante.getEmail() != null && !estudiante.getEmail().isBlank()) {
            estudiante.setId(contadorId.getAndIncrement());
            estudiantes.add(estudiante);
            return estudiante;
        }
        boolean emailExistente = estudiantes.stream()
                .anyMatch(e -> e.getEmail().equalsIgnoreCase(estudiante.getEmail()));
        if (emailExistente) {
            throw new IllegalArgumentException("El email del estudiante ya está registrado");
        }
        throw new IllegalArgumentException("El email del estudiante es inválido");
    }

    public void DarDeBajaEstudiante(Long id) {
        estudiantes.removeIf(estudiante -> estudiante.getId().equals(id));
    }

}
