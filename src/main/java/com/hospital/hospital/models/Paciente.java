package com.hospital.hospital.models;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "pacientes")
@Data
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private LocalDate fechaNacimiento;
    private String diagnostico;
    private LocalDate fechaIngreso;

    @ManyToOne
    @JoinColumn(name = "medico_id")
    private Medico medico;
}
