package cl.ipss.eva3_varas_brayan.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "profesores")
@PrimaryKeyJoinColumn(name = "persona_id")
public class Profesor extends Persona {

    @NotBlank(message = "La especialidad del profesor es obligatoria")
    @Column(nullable = false, length = 100)
    private String especialidad;
}
