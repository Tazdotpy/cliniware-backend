package com.cliniware.cliniware.controller;

import com.cliniware.cliniware.repository.CitaRepository;
import com.cliniware.cliniware.repository.EspecialidadRepository;
import com.cliniware.cliniware.repository.MedicoRepository;
import com.cliniware.cliniware.repository.PacienteRepository;
import com.cliniware.cliniware.repository.PagoRepository;
import com.cliniware.cliniware.repository.ServicioRepository;
import com.cliniware.cliniware.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final UsuarioRepository usuarioRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;
    private final CitaRepository citaRepository;
    private final PagoRepository pagoRepository;
    private final ServicioRepository servicioRepository;
    private final EspecialidadRepository especialidadRepository;

    public record Stats(long usuarios, long pacientes, long medicos, long citas, long pagos, long servicios,
                         long especialidades) {}

    @GetMapping("/stats")
    public Stats stats() {
        return new Stats(
                usuarioRepository.count(),
                pacienteRepository.count(),
                medicoRepository.count(),
                citaRepository.count(),
                pagoRepository.count(),
                servicioRepository.count(),
                especialidadRepository.count());
    }
}
