package cl.ipss.eva3_varas_brayan.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "jefes_directos")
@PrimaryKeyJoinColumn(name = "persona_id")
public class JefeDirecto extends Persona {

    @NotBlank(message = "El cargo del supervisor en la empresa es obligatorio")
    @Column(nullable = false, length = 80)
    private String cargo;
}
