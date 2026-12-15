package cl.ipss.eva3_varas_brayan.repository;

import cl.ipss.eva3_varas_brayan.model.PracticaProfesional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PracticaRepository extends JpaRepository<PracticaProfesional, Long> {
    List<PracticaProfesional> findByEstudianteId(Long estudianteId);
}
