// Tema:
// Shunting Yard convierte notación infija en postfija mediante una pila de operadores. Se trabaja con tokens separados por espacios, operadores binarios asociativos a izquierda y paréntesis; se valida la alternancia de operandos y operadores.
// Modalidad: modelo de procesamiento de lenguajes.
// Compilar: javac --release 21 -encoding UTF-8 ShuntingYard.java MainPostfija.java
// Ejecutar: java MainPostfija

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class ShuntingYard {
    // Codifica la precedencia: multiplicación y división se agrupan antes que suma y resta.
    private static int prioridad(String op) {
        return switch (op) {
            case "+", "-" -> 1;
            case "*", "/" -> 2;
            default -> 0;
        };
    }
    // Transforma una expresión infija en una secuencia postfija sin evaluarla.
    public static String convertir(String expresion) {
        if (expresion.isBlank() || expresion.length() > 256) throw new IllegalArgumentException("Entrada");
        List<String> salida = new ArrayList<>();
        ArrayDeque<String> pila = new ArrayDeque<>();
        // Controla la alternancia sintáctica de operandos y operadores binarios.
        boolean esperaOperando = true;
        for (String t : expresion.strip().split("\\s+")) {
            if (t.matches("[0-9]+") && esperaOperando) {
                // Los operandos pasan directamente a la salida.
                salida.add(t);
                esperaOperando = false;
            } else if (t.equals("(") && esperaOperando) {
                pila.push(t);
            } else if (t.equals(")") && !esperaOperando) {
                // Al cerrar un paréntesis, libera los operadores de esa subexpresión.
                while (!pila.isEmpty() && !pila.peek().equals("(")) salida.add(pila.pop());
                if (pila.isEmpty()) throw new IllegalArgumentException("Parentesis");
                pila.pop();
            } else if (prioridad(t) > 0 && !esperaOperando) {
                // Libera operadores de mayor o igual precedencia; el empate preserva asociatividad izquierda.
                while (!pila.isEmpty() && prioridad(pila.peek()) >= prioridad(t)) salida.add(pila.pop());
                pila.push(t);
                esperaOperando = true;
            } else throw new IllegalArgumentException("Token inesperado: " + t);
        }
        if (esperaOperando) throw new IllegalArgumentException("Operando esperado");
        // Completa la salida con operadores pendientes y detecta paréntesis sin cerrar.
        while (!pila.isEmpty()) {
            String op = pila.pop();
            if (op.equals("(")) throw new IllegalArgumentException("Parentesis");
            salida.add(op);
        }
        return String.join(" ", salida);
    }
}

// Salida esperada:
// 2 3 4 * +
// 2 3 + 4 *
