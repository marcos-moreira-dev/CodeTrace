package com.mmdev.facturador.facturacion;

import java.util.ArrayList;
import java.util.List;
import com.mmdev.facturador.catalogo.CatalogoRepository;
import com.mmdev.facturador.dominio.CalculadoraFactura;
import com.mmdev.facturador.dominio.Linea;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VistaPreviaService {
    private final CatalogoRepository catalogo;
    private final CalculadoraFactura calculadora = new CalculadoraFactura();

    public VistaPreviaService(CatalogoRepository catalogo) {
        this.catalogo = catalogo;
    }

    // Una instantánea de lectura coherente evita combinar precios de distintos momentos.
    // No crea factura, reserva números, ni contacta servicios externos.
    @Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
    public VistaPrevia calcular(VistaPreviaSolicitud solicitud) {
        var resueltas = resolver(solicitud);
        return new VistaPrevia("SIMULACION", solicitud.fecha(),
                calculadora.calcular(resueltas.stream().map(LineaResuelta::linea).toList()));
    }

    // El borrador y la vista previa comparten exactamente la selección de tarifas.
    List<LineaResuelta> resolver(VistaPreviaSolicitud solicitud) {
        if (solicitud == null || solicitud.fecha() == null || solicitud.detalles() == null
                || solicitud.detalles().isEmpty() || solicitud.detalles().size() > 100) {
            throw new IllegalArgumentException("Indica fecha y entre 1 y 100 detalles");
        }
        var lineas = new ArrayList<LineaResuelta>();
        for (var detalle : solicitud.detalles()) {
            if (detalle == null || detalle.productoId() <= 0) {
                throw new IllegalArgumentException("Producto inválido");
            }
            var producto = catalogo.buscar(detalle.productoId())
                    .orElseThrow(() -> new IllegalArgumentException("Producto no disponible"));
            var tarifa = catalogo.tarifaSimulada(producto.categoriaTributaria(), solicitud.fecha())
                    .orElseThrow(() -> new IllegalArgumentException("No existe tarifa de simulación vigente"));
            lineas.add(new LineaResuelta(producto, tarifa, new Linea(producto.codigo(),
                    detalle.cantidad(), producto.precio(), detalle.descuento(), tarifa.codigo(), tarifa.porcentaje())));
        }
        return List.copyOf(lineas);
    }
}
