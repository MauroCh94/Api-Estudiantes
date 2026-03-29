package com.devsenior.api_estudiantes.Controller;

import java.util.List;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.api_estudiantes.Model.Estudiante;
import com.devsenior.api_estudiantes.Service.EstudianteService;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    public final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public List<Estudiante> ListarEstudiantes() {
        return estudianteService.ListarEstudiantes();
    }


    @GetMapping("/buscar")
    public ResponseEntity<Estudiante> BuscarEstudiantePorEmail(@RequestParam String email) {
        return estudianteService.BuscarEstudiantePorEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Estudiante> IncribirEstudiante(@RequestBody Estudiante estudiante) {
        try {
            Estudiante nuevoEstudiante = estudianteService.IncribirEstudiante(estudiante);
            return ResponseEntity.status(201).body(nuevoEstudiante);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> DarDeBajaEstudiante(@PathVariable Long id) {
        estudianteService.DarDeBajaEstudiante(id);
        return ResponseEntity.noContent().build();
    }

    

    
    
    




    

}
