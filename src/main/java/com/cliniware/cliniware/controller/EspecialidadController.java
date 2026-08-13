package com.cliniware.cliniware.controller;

import com.cliniware.cliniware.model.Especialidad;
import com.cliniware.cliniware.service.EspecialidadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/especialidades")
@RequiredArgsConstructor
public class EspecialidadController {

    private final EspecialidadService especialidadService;

    @GetMapping
    public List<Especialidad> listar() {
        return especialidadService.listar();
    }

    @GetMapping("/{id}")
    public Especialidad obtener(@PathVariable Long id) {
        return especialidadService.obtener(id);
    }

    @PostMapping
    public Especialidad crear(@Valid @RequestBody Especialidad especialidad) {
        return especialidadService.crear(especialidad);
    }

    @PutMapping("/{id}")
    public Especialidad actualizar(@PathVariable Long id, @Valid @RequestBody Especialidad especialidad) {
        return especialidadService.actualizar(id, especialidad);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        especialidadService.eliminar(id);
    }
}
