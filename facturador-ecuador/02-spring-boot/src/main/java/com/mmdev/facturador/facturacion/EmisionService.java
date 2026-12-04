package com.mmdev.facturador.facturacion;

import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmisionService {
    private final EmisionRepository repositorio;
    public EmisionService(EmisionRepository repositorio) { this.repositorio = repositorio; }

    @Transactional
    public FacturaEmitida emitir(long id, EmisionSolicitud solicitud) {
        if (solicitud == null || solicitud.claveSolicitud() == null || solicitud.version() == null
                || solicitud.plazoDias() == null || solicitud.plazoDias() < 0 || solicitud.plazoDias() > 365
                || solicitud.formaPago() == null
                || !Set.of("DEMO_EFECTIVO", "DEMO_TRANSFERENCIA").contains(solicitud.formaPago()))
            throw new IllegalArgumentException("Solicitud de emisión simulada inválida");
        var f = repositorio.bloquear(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Factura no encontrada"));
        if (!f.estado().equals("BORRADOR")) {
            // Un reintento con la misma clave recupera el resultado, no asigna otro número.
            if (solicitud.claveSolicitud().equals(f.clave())) return obtener(id);
            throw conflicto("La factura ya fue emitida");
        }
        if (f.version() != solicitud.version()) throw conflicto("Revisa la versión del borrador");
        if (f.total().signum() <= 0) throw new IllegalArgumentException("La emisión de este ejercicio requiere total positivo");
        if (!repositorio.consistente(id)) throw conflicto("Catálogo o importes cambiaron; vuelve a guardar y revisar");
        var serie = repositorio.reservar(f.emisorId()).orElseThrow(() -> conflicto("Serie agotada o no configurada"));
        repositorio.emitir(id, serie, solicitud, f.total());
        return obtener(id);
    }

    @Transactional(readOnly = true)
    public FacturaEmitida obtener(long id) {
        return repositorio.buscar(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Factura emitida no encontrada"));
    }

    private ResponseStatusException conflicto(String mensaje) {
        return new ResponseStatusException(HttpStatus.CONFLICT, mensaje);
    }
}
