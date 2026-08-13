package com.cliniware.cliniware.service;

import com.cliniware.cliniware.model.Cita;
import com.cliniware.cliniware.repository.CitaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CitaService {

    private final CitaRepository citaRepository;

    public List<Cita> listar() {
        return citaRepository.findAll();
    }

    public List<Cita> listarPorPaciente(Long pacienteId) {
        return citaRepository.findByPacienteId(pacienteId);
    }

    public List<Cita> listarPorMedico(Long medicoId) {
        return citaRepository.findByMedicoId(medicoId);
    }

    public Cita obtener(Long id) {
        return citaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cita no encontrada"));
    }

    public Cita crear(Cita cita) {
        cita.setNumeroCita(generarNumeroCita());
        if (cita.getEstado() == null) {
            cita.setEstado(Cita.Estado.PENDIENTE);
        }
        return citaRepository.save(cita);
    }

    public Cita actualizar(Long id, Cita datos) {
        Cita cita = obtener(id);
        cita.setPaciente(datos.getPaciente());
        cita.setMedico(datos.getMedico());
        cita.setServicio(datos.getServicio());
        cita.setFecha(datos.getFecha());
        cita.setHora(datos.getHora());
        cita.setEstado(datos.getEstado());
        cita.setMotivo(datos.getMotivo());
        cita.setNotas(datos.getNotas());
        return citaRepository.save(cita);
    }

    public void eliminar(Long id) {
        citaRepository.delete(obtener(id));
    }

    // ponytail: count()+1 sequence, not concurrency-safe; swap for a DB sequence if
    // simultaneous bookings become common.
    private String generarNumeroCita() {
        return String.format("CITA-%06d", citaRepository.count() + 1);
    }
}
