package com.cliniware.cliniware.service;

import com.cliniware.cliniware.model.Paciente;
import com.cliniware.cliniware.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public List<Paciente> listar() {
        return pacienteRepository.findAll();
    }

    public List<Paciente> buscar(String texto) {
        return pacienteRepository.findByNombreContainingIgnoreCaseOrApellidoContainingIgnoreCase(texto, texto);
    }

    public Paciente obtener(Long id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Paciente no encontrado"));
    }

    public Paciente crear(Paciente paciente) {
        paciente.setNumeroExpediente(generarNumeroExpediente());
        paciente.setFechaRegistro(LocalDateTime.now());
        return pacienteRepository.save(paciente);
    }

    public Paciente actualizar(Long id, Paciente datos) {
        Paciente paciente = obtener(id);
        paciente.setNombre(datos.getNombre());
        paciente.setApellido(datos.getApellido());
        paciente.setCedula(datos.getCedula());
        paciente.setFechaNacimiento(datos.getFechaNacimiento());
        paciente.setSexo(datos.getSexo());
        paciente.setTelefono(datos.getTelefono());
        paciente.setEmail(datos.getEmail());
        paciente.setDireccion(datos.getDireccion());
        return pacienteRepository.save(paciente);
    }

    public void eliminar(Long id) {
        pacienteRepository.delete(obtener(id));
    }

    // ponytail: count()+1 sequence, not concurrency-safe; swap for a DB sequence if
    // simultaneous registrations become common.
    private String generarNumeroExpediente() {
        return String.format("EXP-%06d", pacienteRepository.count() + 1);
    }
}
