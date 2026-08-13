package com.cliniware.cliniware.repository;

import com.cliniware.cliniware.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PagoRepository extends JpaRepository<Pago, Long> {

    List<Pago> findByCitaId(Long citaId);

    Optional<Pago> findByNumeroRecibo(String numeroRecibo);
}
