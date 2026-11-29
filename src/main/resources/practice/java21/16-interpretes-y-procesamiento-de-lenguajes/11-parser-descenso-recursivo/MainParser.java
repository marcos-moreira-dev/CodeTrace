// Tema:
// Descenso recursivo: expresión = término {(+|-) término}; término = factor {(*|/) factor}; factor = NUM | ID | '(' expresión ')'. Los bucles asocian a izquierda y las llamadas reflejan precedencia. El AST conserva la estructura, no evalúa.
// Modalidad: modelo de procesamiento de lenguajes.
// Compilar: javac --release 21 -encoding UTF-8 Token.java Lexer.java Nodo.java Parser.java MainParser.java
// Ejecutar: java MainParser

public class MainParser {
    // Contrasta precedencia, paréntesis y asociatividad izquierda mediante la representación prefija del AST.
    public static void main(String[] args) throws Exception {
        System.out.println(new Parser("2 + 3 * 4").analizar().prefijo());
        System.out.println(new Parser("(2 + 3) * 4").analizar().prefijo());
        System.out.println(new Parser("9 - 3 - 2").analizar().prefijo());
        // Comprueba que una expresión incompleta no se acepte como válida.
        try { new Parser("2 +").analizar(); }
        catch (IllegalArgumentException e) { System.out.println("Sintaxis invalida"); }
    }
}

// Salida esperada:
// (+ 2 (* 3 4))
// (* (+ 2 3) 4)
// (- (- 9 3) 2)
// Sintaxis invalida
