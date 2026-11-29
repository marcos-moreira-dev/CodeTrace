// Tema:
// PBKDF2 deriva una clave de una contraseña y una sal. La sal no es secreta; evita compartir la misma derivación entre registros. El costo de 20000 iteraciones es solo para esta práctica, no una recomendación de producción.
// Modalidad: ejecución real con datos de prueba.
// Compilar: javac --release 21 -encoding UTF-8 PBKDF2Demo.java
// Ejecutar: java PBKDF2Demo

import java.security.*;
import java.util.Arrays;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PBKDF2Demo {
    // Deriva 256 bits de material de clave mediante un cálculo iterado dependiente de contraseña y sal.
    static byte[] derivar(char[] contrasena, byte[] sal) throws Exception {
        // Fija el costo computacional de esta demostración; un sistema real debe elegir parámetros adecuados a su amenaza.
        PBEKeySpec spec = new PBEKeySpec(contrasena, sal, 20000, 256);
        try { return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded(); }
        finally { spec.clearPassword(); }
    }

    // Compara derivaciones con la misma sal para comprobar una contraseña correcta y otra incorrecta.
    public static void main(String[] args) throws Exception {
        byte[] sal = new byte[16];
        new SecureRandom().nextBytes(sal);
        char[] contrasena = {'d','e','m','o'};
        char[] distinta = {'o','t','r','a'};
        try {
            byte[] hash = derivar(contrasena, sal);
            System.out.println("Correcta: " + MessageDigest.isEqual(hash, derivar(contrasena, sal)));
            System.out.println("Incorrecta: " + MessageDigest.isEqual(hash, derivar(distinta, sal)));
        } finally {
            // Sobrescribe los arreglos de contraseñas que controla el ejemplo para limitar su permanencia en memoria.
            Arrays.fill(contrasena, '\0');
            Arrays.fill(distinta, '\0');
        }
    }
}

// Salida esperada:
// Correcta: true
// Incorrecta: false
