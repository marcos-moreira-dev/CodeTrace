package com.mmdev.facturador.facturacion;

import com.mmdev.facturador.clientes.ClienteRepository;
import com.mmdev.facturador.dominio.CalculadoraFactura;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BorradorService {
    private final BorradorRepository repositorio;
    private final ClienteRepository clientes;
    private final VistaPreviaService previa;
    private final CalculadoraFactura calculadora = new CalculadoraFactura();

    public BorradorService(BorradorRepository repositorio, ClienteRepository clientes, VistaPreviaService previa) {
        this.repositorio = repositorio;
        this.clientes = clientes;
        this.previa = previa;
    }

    @Transactional(isolation = Isolation.REPEATABLE_READ)
    public Borrador guardar(Long id, BorradorSolicitud solicitud) {
        if (solicitud == null || !clientes.existe(solicitud.clienteId()))
            throw new IllegalArgumentException("Cliente no disponible");
        var lineas = previa.resolver(solicitud.vistaPrevia());
        var totales = calculadora.calcular(lineas.stream().map(LineaResuelta::linea).toList());
        long factura;
        if (id == null) {
            factura = repositorio.crear(solicitud.clienteId(), solicitud.fecha(), totales);
        } else {
            if (solicitud.version() == null || !repositorio.actualizar(id, solicitud.version(),
                    solicitud.clienteId(), solicitud.fecha(), totales))
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Borrador obsoleto o no editable");
            factura = id;
        }
        // Si falla una inserción, Spring revierte cabecera, detalles e impuestos juntos.
        repositorio.reemplazarDetalles(factura, lineas, totales);
        return obtener(factura);
    }

    @Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
    public Borrador obtener(long id) {
        return repositorio.buscar(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Borrador no encontrado"));
    }
}
