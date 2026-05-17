package com.hospital.hospital.controllers;

import com.hospital.hospital.models.Paciente;
import com.hospital.hospital.services.ServicioGeneral;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/web/pacientes")
public class PacienteWebController {

    @Autowired
    private ServicioGeneral servicio;

    // GET /web/pacientes  o  /web/pacientes?nombre=  o  ?diagnostico=
    @GetMapping
    public String listar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String diagnostico,
            Model model) {

        if (nombre != null && !nombre.isBlank()) {
            model.addAttribute("pacientes", servicio.listarPacientesPorNombre(nombre));
            model.addAttribute("filtroNombre", nombre);
        } else if (diagnostico != null && !diagnostico.isBlank()) {
            model.addAttribute("pacientes", servicio.listarPacientesPorDiagnostico(diagnostico));
            model.addAttribute("filtroDiagnostico", diagnostico);
        } else {
            model.addAttribute("pacientes", servicio.listarPacientes());
        }
        return "pacientes/lista";
    }

    // GET /web/pacientes/{id}
    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        Paciente paciente = servicio.obtenerPacientePorId(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        model.addAttribute("paciente", paciente);
        return "pacientes/detalle";
    }

    // GET /web/pacientes/nueva
    @GetMapping("/nueva")
    public String formularioNuevo(Model model) {
        model.addAttribute("paciente", new Paciente());
        model.addAttribute("medicos", servicio.listarMedicos());
        return "pacientes/nueva";
    }

    // POST /web/pacientes/nueva
    @PostMapping("/nueva")
    public String guardarNuevo(@ModelAttribute Paciente paciente, @RequestParam Long medicoId) {
        servicio.obtenerMedicoPorId(medicoId).ifPresent(paciente::setMedico);
        servicio.guardarPaciente(paciente);
        return "redirect:/web/pacientes";
    }

    // GET /web/pacientes/editar/{id}
    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Paciente paciente = servicio.obtenerPacientePorId(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        model.addAttribute("paciente", paciente);
        model.addAttribute("medicos", servicio.listarMedicos());
        return "pacientes/editar";
    }

    // POST /web/pacientes/editar/{id}
    @PostMapping("/editar/{id}")
    public String guardarEdicion(@PathVariable Long id, @ModelAttribute Paciente datos, @RequestParam Long medicoId) {
        Paciente paciente = servicio.obtenerPacientePorId(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        paciente.setNombre(datos.getNombre());
        paciente.setFechaNacimiento(datos.getFechaNacimiento());
        paciente.setDiagnostico(datos.getDiagnostico());
        paciente.setFechaIngreso(datos.getFechaIngreso());
        servicio.obtenerMedicoPorId(medicoId).ifPresent(paciente::setMedico);
        servicio.guardarPaciente(paciente);
        return "redirect:/web/pacientes";
    }

    // POST /web/pacientes/borrar/{id}
    @PostMapping("/borrar/{id}")
    public String borrar(@PathVariable Long id) {
        servicio.borrarPaciente(id);
        return "redirect:/web/pacientes";
    }
}
