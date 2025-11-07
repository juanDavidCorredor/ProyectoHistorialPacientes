package com.paciente.historial.infraestructure.controller;

import com.paciente.historial.Domain.model.Entity.PacienteEntity;
import com.paciente.historial.Domain.service.PacientesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clinica/pacientes")
@CrossOrigin(origins = "*")
public class PacientesController {

    private final PacientesService pacientesService;

    public PacientesController(PacientesService pacientesService) {
        this.pacientesService = pacientesService;
    }

    @GetMapping("/lista")
    public List<PacienteEntity> listarPacientes() {
        return pacientesService.listarPacientes();
    }

    @PostMapping("/guardar")
    public PacienteEntity guardarPaciente(@RequestBody PacienteEntity paciente) {
        return pacientesService.guardarPaciente(paciente);
    }
    @GetMapping("/buscar/{id}")
    public ResponseEntity<PacienteEntity> obtenerPacientePorId(@PathVariable Long id) {
        return pacientesService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/delete/{id}")
    public void eliminarPaciente(@PathVariable Long id) {
        pacientesService.eliminarPaciente(id);
    }
    @GetMapping("/edad/{edad}")
    public ResponseEntity<List<PacienteEntity>> obtenerPorEdad(@PathVariable int edad) {
        List<PacienteEntity> pacientes = pacientesService.buscarPorEdad(edad);
        if (pacientes.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(pacientes);
    }
}
