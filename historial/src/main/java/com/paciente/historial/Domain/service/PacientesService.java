package com.paciente.historial.Domain.service;

import com.paciente.historial.Domain.model.Entity.PacienteEntity;
import com.paciente.historial.Domain.repository.PacientesRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacientesService {

    private final PacientesRepository pacientesRepository;

    public PacientesService(PacientesRepository pacientesRepository) {
        this.pacientesRepository = pacientesRepository;
    }

    public List<PacienteEntity> listarPacientes() {
        return pacientesRepository.findAll();
    }

    public PacienteEntity guardarPaciente(PacienteEntity paciente) {
        return pacientesRepository.save(paciente);
    }

    public Optional<PacienteEntity> buscarPorId(Long id) {
        return pacientesRepository.findById(id);
    }

    public void eliminarPaciente(Long id) {
        pacientesRepository.deleteById(id);
    }
    public List<PacienteEntity> buscarPorEdad(int edad) {
        return pacientesRepository.findByEdad(edad);
    }
}
