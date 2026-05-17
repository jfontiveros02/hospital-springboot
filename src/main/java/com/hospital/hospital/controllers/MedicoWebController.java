package com.hospital.hospital.controllers;

import com.hospital.hospital.models.Medico;
import com.hospital.hospital.services.ServicioGeneral;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/web/medicos")
public class MedicoWebController {

    @Autowired
    private ServicioGeneral servicio;

    // GET /web/medicos  o  /web/medicos?especialidad=
    @GetMapping
    public String listar(@RequestParam(required = false) String especialidad, Model model) {
        if (especialidad != null && !especialidad.isBlank()) {
            model.addAttribute("medicos", servicio.listarMedicosPorEspecialidad(especialidad));
            model.addAttribute("filtro", especialidad);
        } else {
            model.addAttribute("medicos", servicio.listarMedicos());
        }
        return "medicos/lista";
    }

    // GET /web/medicos/{id}  - detalle con sus pacientes
    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        Medico medico = servicio.obtenerMedicoPorId(id)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado"));
        model.addAttribute("medico", medico);
        model.addAttribute("pacientes", servicio.listarPacientesDeMedico(id));
        return "medicos/detalle";
    }

    // GET /web/medicos/nueva
    @GetMapping("/nueva")
    public String formularioNuevo(Model model) {
        model.addAttribute("medico", new Medico());
        return "medicos/nueva";
    }

    // POST /web/medicos/nueva
    @PostMapping("/nueva")
    public String guardarNuevo(@ModelAttribute Medico medico) {
        servicio.guardarMedico(medico);
        return "redirect:/web/medicos";
    }

    // GET /web/medicos/editar/{id}
    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Medico medico = servicio.obtenerMedicoPorId(id)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado"));
        model.addAttribute("medico", medico);
        return "medicos/editar";
    }

    // POST /web/medicos/editar/{id}
    @PostMapping("/editar/{id}")
    public String guardarEdicion(@PathVariable Long id, @ModelAttribute Medico datos) {
        Medico medico = servicio.obtenerMedicoPorId(id)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado"));
        medico.setNombre(datos.getNombre());
        medico.setEspecialidad(datos.getEspecialidad());
        medico.setColegiado(datos.getColegiado());
        medico.setTurno(datos.getTurno());
        servicio.guardarMedico(medico);
        return "redirect:/web/medicos";
    }

    // POST /web/medicos/borrar/{id}
    @PostMapping("/borrar/{id}")
    public String borrar(@PathVariable Long id) {
        servicio.borrarMedico(id);
        return "redirect:/web/medicos";
    }
}
