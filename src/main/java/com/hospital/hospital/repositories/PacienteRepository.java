package com.hospital.hospital.repositories;

import com.hospital.hospital.models.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    // Listar pacientes de un médico concreto
    List<Paciente> findByMedicoId(Long medicoId);

    // Filtrar por nombre
    List<Paciente> findByNombreContainingIgnoreCase(String nombre);

    // Filtrar por diagnóstico
    List<Paciente> findByDiagnosticoContainingIgnoreCase(String diagnostico);

    // Buscar pacientes ingresados entre dos fechas
    List<Paciente> findByFechaIngresoBetween(LocalDate desde, LocalDate hasta);
}
