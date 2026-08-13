package com.cliniware.cliniware.controller;

import com.cliniware.cliniware.model.Paciente;
import com.cliniware.cliniware.service.PacienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@RequiredArgsConstructor
public class PacienteController {

    private final PacienteService pacienteService;

    @GetMapping
    public List<Paciente> listar(@RequestParam(required = false) String buscar) {
        return buscar == null ? pacienteService.listar() : pacienteService.buscar(buscar);
    }

    @GetMapping("/{id}")
    public Paciente obtener(@PathVariable Long id) {
        return pacienteService.obtener(id);
    }

    @PostMapping
    public Paciente crear(@Valid @RequestBody Paciente paciente) {
        return pacienteService.crear(paciente);
    }

    @PutMapping("/{id}")
    public Paciente actualizar(@PathVariable Long id, @Valid @RequestBody Paciente paciente) {
        return pacienteService.actualizar(id, paciente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        pacienteService.eliminar(id);
    }
}
