package com.mmdev.facturador.facturacion;

import java.util.UUID;

/** La clave identifica la intención de emitir, incluso si se pierde la respuesta HTTP. */
public record EmisionSolicitud(Integer version, UUID claveSolicitud, String formaPago, Integer plazoDias) {}
