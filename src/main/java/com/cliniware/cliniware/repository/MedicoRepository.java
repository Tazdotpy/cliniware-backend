package com.cliniware.cliniware.repository;

import com.cliniware.cliniware.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    List<Medico> findByActivoTrue();

    List<Medico> findByEspecialidadId(Long especialidadId);

    Optional<Medico> findByUsuarioId(Long usuarioId);
}
