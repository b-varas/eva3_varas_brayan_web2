package cl.ipss.eva3_varas_brayan.controller;

import cl.ipss.eva3_varas_brayan.model.PracticaProfesional;
import cl.ipss.eva3_varas_brayan.service.PracticaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Endpoints REST para el perfil Estudiante.
 * Restringido exclusivamente a operaciones de creación y lectura de sus prácticas.
 */
@RestController
@RequestMapping("/api/estudiantes/practicas")
@RequiredArgsConstructor
public class EstudiantePracticaController {

    private final PracticaService practicaService;

    @PostMapping
    public ResponseEntity<PracticaProfesional> agregarPractica(@Valid @RequestBody PracticaProfesional practica) {
        PracticaProfesional nueva = practicaService.registrarPractica(practica);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    @GetMapping("/estudiante/{estudianteId}")
    public ResponseEntity<List<PracticaProfesional>> leerMisPracticas(@PathVariable Long estudianteId) {
        return ResponseEntity.ok(practicaService.listarPracticasPorEstudiante(estudianteId));
    }
}
