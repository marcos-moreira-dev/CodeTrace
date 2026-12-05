# Acceso e identidad

## ¿Qué clase de producto es?

Un sistema de acceso comprueba quién es una persona antes de permitirle operar. Autenticación identifica; autorización decide qué puede hacer esa identidad. Una sesión representa el acceso durante un periodo.

## Conceptos y flujo

Usuario, credenciales, sesión, permiso, error de acceso. Introducción de datos → validación → acceso o rechazo.

## Reglas del dominio

No revelar credenciales ni confiar solo en validación del navegador; el servidor debe decidir permisos reales. La recuperación de cuenta es otro flujo.

## Qué representa este arquetipo

La interfaz simula acceso; no equivale a seguridad real.

![Resultado real del arquetipo](capturas/escritorio.png)

[Capturas y variantes](capturas/README.md) · [Diseño](DISENO.md) · [Orden de construcción](BUILD_ORDER.md)

Este documento se consulta antes de BUILD_ORDER.md. No es un ejercicio de mecanografía.
