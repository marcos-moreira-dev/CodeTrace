# Inyección de dependencias y Strategy

## Objetivo

Distinguir contrato Java, implementación concreta, bean y selección con @Qualifier. No se necesita una fábrica propia para crear los beans del ejercicio.

## Bottom-up

PriceRule.java → StandardRule.java y LoyaltyRule.java → PricingService.java → PricingController.java → PricingApp.java → PricingTest.java.

## Top-down

Bosqueja quote(cents) y descubre qué política debe utilizar el servicio. Define la interfaz y las dos implementaciones.

## Híbrido

Prueba PricingService sin Spring, inyectando una implementación directamente. Después deja que Spring seleccione el bean loyalty.

## Reto

1000 centavos producen 900 por fidelidad y 1000 con la regla estándar. Cambia el qualifier en una copia y predice la respuesta. El dinero se representa como centavos enteros; el redondeo hacia abajo y el rango son reglas didácticas, no reglas fiscales.

## Ejecución

Desde esta carpeta, `mvn test` y después `mvn spring-boot:run`. Las pruebas HTTP usan puerto aleatorio; detén la ejecución manual con Ctrl+C. Ningún proyecto necesita PostgreSQL. Trabaja en una copia.

## Diagrama explicativo

![inyeccion](inyeccion.svg)
