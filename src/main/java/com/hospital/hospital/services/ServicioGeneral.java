package com.hospital.hospital.services;

import com.hospital.hospital.models.Medico;
import com.hospital.hospital.models.Paciente;
import com.hospital.hospital.repositories.MedicoRepository;
import com.hospital.hospital.repositories.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ServicioGeneral {

    @Autowired
    private MedicoRepository medicoRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    // ===================== MEDICOS =====================

    public List<Medico> listarMedicos() {
        return medicoRepository.findAll();
    }

    public List<Medico> listarMedicosPorEspecialidad(String especialidad) {
        return medicoRepository.findByEspecialidadContainingIgnoreCase(especialidad);
    }

    public List<Medico> listarMedicosPorNombre(String nombre) {
        return medicoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public Optional<Medico> obtenerMedicoPorId(Long id) {
        return medicoRepository.findById(id);
    }

    public Medico guardarMedico(Medico medico) {
        return medicoRepository.save(medico);
    }

    public void borrarMedico(Long id) {
        medicoRepository.deleteById(id);
    }

    // ===================== PACIENTES =====================

    public List<Paciente> listarPacientes() {
        return pacienteRepository.findAll();
    }

    public List<Paciente> listarPacientesPorNombre(String nombre) {
        return pacienteRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Paciente> listarPacientesPorDiagnostico(String diagnostico) {
        return pacienteRepository.findByDiagnosticoContainingIgnoreCase(diagnostico);
    }

    public List<Paciente> listarPacientesDeMedico(Long medicoId) {
        return pacienteRepository.findByMedicoId(medicoId);
    }

    public List<Paciente> listarPacientesPorFechas(LocalDate desde, LocalDate hasta) {
        return pacienteRepository.findByFechaIngresoBetween(desde, hasta);
    }

    public Optional<Paciente> obtenerPacientePorId(Long id) {
        return pacienteRepository.findById(id);
    }

    public Paciente guardarPaciente(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    public void borrarPaciente(Long id) {
        pacienteRepository.deleteById(id);
    }

    // ===================== REASIGNAR PACIENTE =====================

    public Paciente reasignarPaciente(Long pacienteId, Long nuevoMedicoId) {
        Paciente paciente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        Medico nuevoMedico = medicoRepository.findById(nuevoMedicoId)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado"));
        paciente.setMedico(nuevoMedico);
        return pacienteRepository.save(paciente);
    }
}
