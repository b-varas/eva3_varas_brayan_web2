package cl.ipss.eva3_varas_brayan.repository;

import cl.ipss.eva3_varas_brayan.model.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
}
