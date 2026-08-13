package com.cliniware.cliniware.repository;

import com.cliniware.cliniware.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Long> {

    List<Cita> findByPacienteId(Long pacienteId);

    List<Cita> findByMedicoId(Long medicoId);

    List<Cita> findByFecha(LocalDate fecha);

    List<Cita> findByEstado(Cita.Estado estado);
}
