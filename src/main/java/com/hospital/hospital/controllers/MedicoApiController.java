package com.hospital.hospital.controllers;

import com.hospital.hospital.models.Medico;
import com.hospital.hospital.services.ServicioGeneral;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/medicos")
public class MedicoApiController {

    @Autowired
    private ServicioGeneral servicio;

    // GET /api/medicos  o  /api/medicos?especialidad=cardiologia  o  ?nombre=juan
    @GetMapping
    public List<Medico> listar(
            @RequestParam(required = false) String especialidad,
            @RequestParam(required = false) String nombre) {

        if (especialidad != null) return servicio.listarMedicosPorEspecialidad(especialidad);
        if (nombre != null) return servicio.listarMedicosPorNombre(nombre);
        return servicio.listarMedicos();
    }

    // GET /api/medicos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Medico> obtener(@PathVariable Long id) {
        return servicio.obtenerMedicoPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/medicos
    @PostMapping
    public Medico crear(@RequestBody Medico medico) {
        return servicio.guardarMedico(medico);
    }

    // PUT /api/medicos/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Medico> actualizar(@PathVariable Long id, @RequestBody Medico datos) {
        return servicio.obtenerMedicoPorId(id).map(medico -> {
            medico.setNombre(datos.getNombre());
            medico.setEspecialidad(datos.getEspecialidad());
            medico.setColegiado(datos.getColegiado());
            medico.setTurno(datos.getTurno());
            return ResponseEntity.ok(servicio.guardarMedico(medico));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/medicos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id) {
        if (servicio.obtenerMedicoPorId(id).isEmpty()) return ResponseEntity.notFound().build();
        servicio.borrarMedico(id);
        return ResponseEntity.noContent().build();
    }
}
