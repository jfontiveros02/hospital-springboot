package com.hospital.hospital.controllers;

import com.hospital.hospital.models.Paciente;
import com.hospital.hospital.services.ServicioGeneral;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteApiController {

    @Autowired
    private ServicioGeneral servicio;

    // GET /api/pacientes  o  ?nombre=  o  ?diagnostico=  o  ?medicoId=  o  ?desde=&hasta=
    @GetMapping
    public List<Paciente> listar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String diagnostico,
            @RequestParam(required = false) Long medicoId,
            @RequestParam(required = false) String desde,
            @RequestParam(required = false) String hasta) {

        if (nombre != null) return servicio.listarPacientesPorNombre(nombre);
        if (diagnostico != null) return servicio.listarPacientesPorDiagnostico(diagnostico);
        if (medicoId != null) return servicio.listarPacientesDeMedico(medicoId);
        if (desde != null && hasta != null)
            return servicio.listarPacientesPorFechas(LocalDate.parse(desde), LocalDate.parse(hasta));
        return servicio.listarPacientes();
    }

    // GET /api/pacientes/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Paciente> obtener(@PathVariable Long id) {
        return servicio.obtenerPacientePorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/pacientes
    @PostMapping
    public Paciente crear(@RequestBody Paciente paciente) {
        return servicio.guardarPaciente(paciente);
    }

    // PUT /api/pacientes/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Paciente> actualizar(@PathVariable Long id, @RequestBody Paciente datos) {
        return servicio.obtenerPacientePorId(id).map(paciente -> {
            paciente.setNombre(datos.getNombre());
            paciente.setFechaNacimiento(datos.getFechaNacimiento());
            paciente.setDiagnostico(datos.getDiagnostico());
            paciente.setFechaIngreso(datos.getFechaIngreso());
            if (datos.getMedico() != null) paciente.setMedico(datos.getMedico());
            return ResponseEntity.ok(servicio.guardarPaciente(paciente));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/pacientes/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id) {
        if (servicio.obtenerPacientePorId(id).isEmpty()) return ResponseEntity.notFound().build();
        servicio.borrarPaciente(id);
        return ResponseEntity.noContent().build();
    }

    // PATCH /api/pacientes/{id}/reasignar?nuevoMedicoId=2
    @PatchMapping("/{id}/reasignar")
    public ResponseEntity<Paciente> reasignar(@PathVariable Long id, @RequestParam Long nuevoMedicoId) {
        try {
            return ResponseEntity.ok(servicio.reasignarPaciente(id, nuevoMedicoId));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
