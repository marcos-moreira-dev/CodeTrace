// Tema:
// Un protocolo de aplicación define una gramática y errores. Modelo de solicitud CONSULTAR producto, con longitud y caracteres permitidos. El analizador separa sintaxis de reglas del dominio; no usa sockets.
// Modalidad: modelo teórico.
// Compilar: javac --release 21 -encoding UTF-8 Solicitud.java Respuesta.java ProtocoloTexto.java MainProtocolo.java
// Ejecutar: java MainProtocolo

// Representa el resultado lógico del protocolo mediante un código y un mensaje.
public record Respuesta(int codigo, String mensaje) {
    // Serializa el resultado al formato textual acordado por ambos participantes.
    public String codificar() { return codigo + " " + mensaje; }
}

// Salida esperada:
// 200 12
// 404 No encontrado
// 400 Sintaxis invalida
