package cl.ipss.eva3_varas_brayan.model;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

/**
 * Entidad central que relaciona al Estudiante, Profesor Supervisor,
 * Empresa y Jefe Directo junto con los detalles de la práctica.
 */
@Getter
@Setter
@Entity
@Table(name = "practicas_profesionales")
public class PracticaProfesional extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La fecha de inicio es obligatoria")
    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @NotNull(message = "La fecha de término es obligatoria")
    @Column(name = "fecha_termino", nullable = false)
    private LocalDate fechaTermino;

    @NotBlank(message = "La descripción de actividades es obligatoria")
    @Column(name = "descripcion_actividades", nullable = false, columnDefinition = "TEXT")
    private String descripcionActividades;

    @Column(length = 30)
    private String estado = "EN_CURSO";

    @Valid
    @NotNull(message = "Debe asociar un estudiante")
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "estudiante_id", nullable = false)
    private Estudiante estudiante;

    @Valid
    @NotNull(message = "Debe asociar un profesor supervisor")
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "profesor_id", nullable = false)
    private Profesor profesorSupervisor;

    @Valid
    @NotNull(message = "Debe asociar una empresa")
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "empresa_id", nullable = false)
    private Empresa empresa;

    @Valid
    @NotNull(message = "Debe asociar un jefe directo")
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "jefe_directo_id", nullable = false)
    private JefeDirecto jefeDirecto;
}
