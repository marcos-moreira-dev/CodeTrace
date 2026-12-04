package com.mmdev.facturador.sri;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Ejercicio del algoritmo de la ficha SRI 2.34, sección 5.2.
 * Comprueba estructura, no existencia del RUC, habilitación ni autorización.
 * No está conectado al simulador ni a un servicio externo.
 */
public final class ClaveAcceso {
    private ClaveAcceso() {}

    public static String certificacion(LocalDate fecha, String tipo, String ruc,
                                       String serie, long secuencial, String codigo) {
        if (fecha == null || fecha.getYear()<1 || fecha.getYear()>9999
                || !("01".equals(tipo) || "04".equals(tipo))
                || !digitos(ruc,13) || !digitos(serie,6) || !digitos(codigo,8)
                || secuencial<1 || secuencial>999999999)
            throw new IllegalArgumentException("Campos inválidos de clave de acceso");
        String cuerpo = fecha.format(DateTimeFormatter.ofPattern("ddMMuuuu", Locale.ROOT))
                + tipo + ruc + "1" + serie
                + String.format(Locale.ROOT,"%09d",secuencial) + codigo + "1";
        return cuerpo + modulo11(cuerpo);
    }

    // Desde la derecha, los factores recorren 2,3,4,5,6,7 y vuelven a 2.
    public static int modulo11(String cadena) {
        if (cadena==null || !cadena.matches("[0-9]+"))
            throw new IllegalArgumentException("Se requieren dígitos ASCII");
        int resto=0, factor=2;
        for (int i=cadena.length()-1; i>=0; i--) {
            resto=(resto+(cadena.charAt(i)-'0')*factor)%11;
            factor=factor==7?2:factor+1;
        }
        int resultado=11-resto;
        return resultado==11?0:resultado==10?1:resultado;
    }

    public static boolean verifica(String clave) {
        return digitos(clave,49) && modulo11(clave.substring(0,48))==clave.charAt(48)-'0';
    }

    private static boolean digitos(String valor,int n) {
        return valor!=null && valor.matches("[0-9]{"+n+"}");
    }
}
