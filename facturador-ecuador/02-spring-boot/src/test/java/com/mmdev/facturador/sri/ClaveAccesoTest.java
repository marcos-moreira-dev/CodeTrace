package com.mmdev.facturador.sri;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClaveAccesoTest {
    @Test void ejemploFichaTecnica() {
        assertEquals(6,ClaveAcceso.modulo11("41261533"));
        assertEquals(0,ClaveAcceso.modulo11("0"));
        assertEquals(1,ClaveAcceso.modulo11("6"));
    }

    @Test void estructuraYVerificacion() {
        String clave=ClaveAcceso.certificacion(LocalDate.of(2026,12,4),"01",
                "0000000000000","001001",1,"12345678");
        assertEquals(49,clave.length());
        assertEquals("041220260100000000000001001001000000001123456781",clave.substring(0,48));
        assertTrue(ClaveAcceso.verifica(clave));
        char ultimo=clave.charAt(48);
        assertFalse(ClaveAcceso.verifica(clave.substring(0,48)+(ultimo=='0'?'1':'0')));
    }

    @Test void rechazaIdentidadFicticiaNoNumerica() {
        assertThrows(IllegalArgumentException.class,()->ClaveAcceso.certificacion(
                LocalDate.of(2026,12,4),"01","EMISOR-DEMO","001001",1,"12345678"));
    }
}
