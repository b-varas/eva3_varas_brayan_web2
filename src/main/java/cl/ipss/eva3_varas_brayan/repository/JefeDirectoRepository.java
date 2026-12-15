package cl.ipss.eva3_varas_brayan.repository;

import cl.ipss.eva3_varas_brayan.model.JefeDirecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JefeDirectoRepository extends JpaRepository<JefeDirecto, Long> {
}
