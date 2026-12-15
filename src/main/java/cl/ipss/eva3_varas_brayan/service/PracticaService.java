package cl.ipss.eva3_varas_brayan.service;

import cl.ipss.eva3_varas_brayan.model.PracticaProfesional;
import cl.ipss.eva3_varas_brayan.repository.PracticaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Capa de servicio que gestiona la lógica de negocio y la integridad
 * transaccional (@Transactional) de las prácticas profesionales.
 */
@Service
@RequiredArgsConstructor
public class PracticaService {

    private final PracticaRepository practicaRepository;

    // ==========================================
    // OPERACIONES PERFIL ESTUDIANTE (Crear y Leer)
    // ==========================================

    @Transactional
    public PracticaProfesional registrarPractica(PracticaProfesional practica) {
        if (practica.getFechaTermino().isBefore(practica.getFechaInicio())) {
            throw new IllegalArgumentException("La fecha de término no puede ser anterior a la fecha de inicio.");
        }
        return practicaRepository.save(practica);
    }

    @Transactional(readOnly = true)
    public List<PracticaProfesional> listarPracticasPorEstudiante(Long estudianteId) {
        return practicaRepository.findByEstudianteId(estudianteId);
    }

    // ==========================================
    // OPERACIONES PERFIL PROFESOR (CRUD Completo)
    // ==========================================

    @Transactional(readOnly = true)
    public List<PracticaProfesional> listarTodasLasPracticas() {
        return practicaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public PracticaProfesional buscarPorId(Long id) {
        return practicaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Práctica no encontrada con ID: " + id));
    }

    @Transactional
    public PracticaProfesional actualizarPractica(Long id, PracticaProfesional datosActualizados) {
        PracticaProfesional existente = buscarPorId(id);

        if (datosActualizados.getFechaTermino().isBefore(datosActualizados.getFechaInicio())) {
            throw new IllegalArgumentException("La fecha de término no puede ser anterior a la fecha de inicio.");
        }

        // Actualiza los datos propios de la práctica
        existente.setFechaInicio(datosActualizados.getFechaInicio());
        existente.setFechaTermino(datosActualizados.getFechaTermino());
        existente.setDescripcionActividades(datosActualizados.getDescripcionActividades());
        existente.setEstado(datosActualizados.getEstado());

        // Actualiza los datos de las entidades asociadas manteniendo sus IDs y auditoría original
        if (datosActualizados.getEstudiante() != null) {
            existente.getEstudiante().setNombreCompleto(datosActualizados.getEstudiante().getNombreCompleto());
            existente.getEstudiante().setEmail(datosActualizados.getEstudiante().getEmail());
            existente.getEstudiante().setTelefono(datosActualizados.getEstudiante().getTelefono());
            existente.getEstudiante().setCarrera(datosActualizados.getEstudiante().getCarrera());
            existente.getEstudiante().setAnioEgreso(datosActualizados.getEstudiante().getAnioEgreso());
        }

        if (datosActualizados.getProfesorSupervisor() != null) {
            existente.getProfesorSupervisor().setNombreCompleto(datosActualizados.getProfesorSupervisor().getNombreCompleto());
            existente.getProfesorSupervisor().setEmail(datosActualizados.getProfesorSupervisor().getEmail());
            existente.getProfesorSupervisor().setTelefono(datosActualizados.getProfesorSupervisor().getTelefono());
            existente.getProfesorSupervisor().setEspecialidad(datosActualizados.getProfesorSupervisor().getEspecialidad());
        }

        if (datosActualizados.getEmpresa() != null) {
            existente.getEmpresa().setNombre(datosActualizados.getEmpresa().getNombre());
            existente.getEmpresa().setDireccion(datosActualizados.getEmpresa().getDireccion());
            existente.getEmpresa().setTelefono(datosActualizados.getEmpresa().getTelefono());
            existente.getEmpresa().setRubro(datosActualizados.getEmpresa().getRubro());
        }

        if (datosActualizados.getJefeDirecto() != null) {
            existente.getJefeDirecto().setNombreCompleto(datosActualizados.getJefeDirecto().getNombreCompleto());
            existente.getJefeDirecto().setEmail(datosActualizados.getJefeDirecto().getEmail());
            existente.getJefeDirecto().setTelefono(datosActualizados.getJefeDirecto().getTelefono());
            existente.getJefeDirecto().setCargo(datosActualizados.getJefeDirecto().getCargo());
        }

        return practicaRepository.save(existente);
    }

    @Transactional
    public void eliminarPractica(Long id) {
        PracticaProfesional existente = buscarPorId(id);
        practicaRepository.delete(existente);
    }
}
