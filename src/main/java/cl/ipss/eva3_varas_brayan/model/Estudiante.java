package cl.ipss.eva3_varas_brayan.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "estudiantes")
@PrimaryKeyJoinColumn(name = "persona_id")
public class Estudiante extends Persona {

    @NotBlank(message = "La carrera técnica es obligatoria")
    @Column(nullable = false, length = 100)
    private String carrera;

    @Column(name = "anio_egreso")
    private Integer anioEgreso;
}
