package com.cliniware.cliniware.service;

import com.cliniware.cliniware.model.Pago;
import com.cliniware.cliniware.repository.PagoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PagoService {

    private static final BigDecimal ITBIS_RATE = new BigDecimal("0.18");

    private final PagoRepository pagoRepository;

    public List<Pago> listar() {
        return pagoRepository.findAll();
    }

    public List<Pago> listarPorCita(Long citaId) {
        return pagoRepository.findByCitaId(citaId);
    }

    public Pago obtener(Long id) {
        return pagoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pago no encontrado"));
    }

    public Pago crear(Pago pago) {
        BigDecimal subtotal = pago.getSubtotal();
        BigDecimal itbis = subtotal.multiply(ITBIS_RATE).setScale(2, RoundingMode.HALF_UP);
        pago.setItbis(itbis);
        pago.setTotal(subtotal.add(itbis));
        pago.setNumeroRecibo(generarNumeroRecibo());
        if (pago.getEstadoPago() == null) {
            pago.setEstadoPago(Pago.EstadoPago.COMPLETO);
        }
        pago.setFechaPago(LocalDateTime.now());
        return pagoRepository.save(pago);
    }

    public Pago actualizar(Long id, Pago datos) {
        Pago pago = obtener(id);
        pago.setMetodoPago(datos.getMetodoPago());
        pago.setEstadoPago(datos.getEstadoPago());
        return pagoRepository.save(pago);
    }

    public void eliminar(Long id) {
        pagoRepository.delete(obtener(id));
    }

    // ponytail: count()+1 sequence, not concurrency-safe; swap for a DB sequence if
    // simultaneous payments become common.
    private String generarNumeroRecibo() {
        return String.format("REC-%06d", pagoRepository.count() + 1);
    }
}
