package com.cliniware.cliniware.config;

import com.cliniware.cliniware.model.Especialidad;
import com.cliniware.cliniware.model.Servicio;
import com.cliniware.cliniware.model.Usuario;
import com.cliniware.cliniware.repository.EspecialidadRepository;
import com.cliniware.cliniware.repository.ServicioRepository;
import com.cliniware.cliniware.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final EspecialidadRepository especialidadRepository;
    private final ServicioRepository servicioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() == 0) {
            usuarioRepository.save(nuevoUsuario("admin", "admin123", "Administrador", Usuario.Rol.ADMIN));
            usuarioRepository.save(nuevoUsuario("recepcion", "rec123", "Recepcionista", Usuario.Rol.RECEPCIONISTA));
        }

        if (especialidadRepository.count() == 0) {
            especialidadRepository.save(nuevaEspecialidad("Cardiología", "Diagnóstico y tratamiento de enfermedades del corazón"));
            especialidadRepository.save(nuevaEspecialidad("Pediatría", "Atención médica infantil"));
            especialidadRepository.save(nuevaEspecialidad("Medicina General", "Consulta médica general"));
            especialidadRepository.save(nuevaEspecialidad("Ginecología", "Salud reproductiva femenina"));
        }

        if (servicioRepository.count() == 0) {
            servicioRepository.save(nuevoServicio("Consulta General", "Consulta médica estándar", new BigDecimal("1500.00")));
            servicioRepository.save(nuevoServicio("Ultrasonido", "Estudio de ultrasonido", new BigDecimal("5000.00")));
            servicioRepository.save(nuevoServicio("Electrocardiograma", "Estudio de electrocardiograma", new BigDecimal("3500.00")));
        }
    }

    private Usuario nuevoUsuario(String username, String password, String nombre, Usuario.Rol rol) {
        Usuario usuario = new Usuario();
        usuario.setUsername(username);
        usuario.setPassword(passwordEncoder.encode(password));
        usuario.setNombre(nombre);
        usuario.setRol(rol);
        usuario.setActivo(true);
        usuario.setFechaCreacion(LocalDateTime.now());
        return usuario;
    }

    private Especialidad nuevaEspecialidad(String nombre, String descripcion) {
        Especialidad especialidad = new Especialidad();
        especialidad.setNombre(nombre);
        especialidad.setDescripcion(descripcion);
        return especialidad;
    }

    private Servicio nuevoServicio(String nombre, String descripcion, BigDecimal precio) {
        Servicio servicio = new Servicio();
        servicio.setNombre(nombre);
        servicio.setDescripcion(descripcion);
        servicio.setPrecio(precio);
        servicio.setActivo(true);
        return servicio;
    }
}
