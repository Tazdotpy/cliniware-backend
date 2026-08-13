package com.cliniware.cliniware.service;

import com.cliniware.cliniware.model.Medico;
import com.cliniware.cliniware.repository.MedicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicoService {

    private final MedicoRepository medicoRepository;

    public List<Medico> listar() {
        return medicoRepository.findAll();
    }

    public List<Medico> listarActivos() {
        return medicoRepository.findByActivoTrue();
    }

    public List<Medico> listarPorEspecialidad(Long especialidadId) {
        return medicoRepository.findByEspecialidadId(especialidadId);
    }

    public Medico obtener(Long id) {
        return medicoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Médico no encontrado"));
    }

    public Medico crear(Medico medico) {
        return medicoRepository.save(medico);
    }

    public Medico actualizar(Long id, Medico datos) {
        Medico medico = obtener(id);
        medico.setNombre(datos.getNombre());
        medico.setApellido(datos.getApellido());
        medico.setTelefono(datos.getTelefono());
        medico.setEmail(datos.getEmail());
        medico.setNumeroColegio(datos.getNumeroColegio());
        medico.setEspecialidad(datos.getEspecialidad());
        medico.setActivo(datos.isActivo());
        return medicoRepository.save(medico);
    }

    public void eliminar(Long id) {
        medicoRepository.delete(obtener(id));
    }
}
