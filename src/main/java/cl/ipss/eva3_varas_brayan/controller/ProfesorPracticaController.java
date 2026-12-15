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
 * Endpoints REST para el perfil Profesor Supervisor.
 * Habilita operaciones CRUD completas para gestión y auditoría académica.
 */
@RestController
@RequestMapping("/api/profesores/practicas")
@RequiredArgsConstructor
public class ProfesorPracticaController {

    private final PracticaService practicaService;

    @PostMapping
    public ResponseEntity<PracticaProfesional> agregarPractica(@Valid @RequestBody PracticaProfesional practica) {
        return new ResponseEntity<>(practicaService.registrarPractica(practica), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<PracticaProfesional>> leerTodasLasPracticas() {
        return ResponseEntity.ok(practicaService.listarTodasLasPracticas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PracticaProfesional> obtenerDetallePractica(@PathVariable Long id) {
        return ResponseEntity.ok(practicaService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PracticaProfesional> actualizarPractica(
            @PathVariable Long id,
            @Valid @RequestBody PracticaProfesional practica) {
        return ResponseEntity.ok(practicaService.actualizarPractica(id, practica));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPractica(@PathVariable Long id) {
        practicaService.eliminarPractica(id);
        return ResponseEntity.noContent().build();
    }
}
