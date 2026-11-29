// Tema:
// Red 2-2-1 con sigmoide, propagación hacia adelante y gradiente del error cuadrático. Los pesos iniciales fijos rompen simetría. El ajuste por muestra calcula deltas antes de cambiar los pesos de salida. Aprende AND como demostración, sin afirmar generalización.
// Modalidad: ejecución real del algoritmo sobre datos pequeños de prueba.
// Compilar: javac --release 21 -encoding UTF-8 RedNeuronalElemental.java
// Ejecutar: java RedNeuronalElemental

public class RedNeuronalElemental {
    // Los pesos conectan las dos entradas con las dos neuronas ocultas; los sesgos desplazan sus activaciones.
    private final double[][] w = {{0.2,-0.3},{-0.4,0.1}};
    private final double[] b = {0.1,-0.1}, v = {0.3,-0.2};
    private double c = 0.1;
    // Transforma una combinación lineal en una activación entre cero y uno, con derivada p(1-p).
    static double sigmoide(double z) { return 1.0 / (1.0 + Math.exp(-z)); }
    // Calcula las activaciones ocultas mediante los pesos de entrada y sus sesgos.
    double[] ocultas(double[] x) {
        double[] h = new double[2];
        for (int j = 0; j < h.length; j++) {
            double z = b[j];
            for (int i = 0; i < x.length; i++) z += w[j][i] * x[i];
            h[j] = sigmoide(z);
        }
        return h;
    }
    // Combina las activaciones ocultas para obtener la predicción de la neurona de salida.
    double salida(double[] h) {
        double z = c;
        for (int j = 0; j < h.length; j++) z += v[j] * h[j];
        return sigmoide(z);
    }
    // Propaga las características por las dos capas sin modificar parámetros.
    double predecir(double[] x) { return salida(ocultas(x)); }
    // Realiza un paso de descenso de gradiente por muestra para reducir el error cuadrático.
    void ajustar(double[] x, double objetivo, double tasa) {
        double[] h = ocultas(x);
        double p = salida(h);
        // Calcula el error de salida multiplicado por la derivada de su activación.
        double delta = (objetivo - p) * p * (1 - p);
        for (int j = 0; j < h.length; j++) {
            // Propaga el error hacia la neurona oculta usando su peso de salida previo a la actualización.
            double dOculta = delta * v[j] * h[j] * (1 - h[j]);
            // Ajusta los pesos de entrada según la contribución de cada característica al error.
            for (int i = 0; i < x.length; i++) w[j][i] += tasa * dOculta * x[i];
            b[j] += tasa * dOculta;
            v[j] += tasa * delta * h[j];
        }
        c += tasa * delta;
    }
    // Mide el error cuadrático medio sobre las muestras proporcionadas.
    double error(double[][] x, double[] y) {
        double suma = 0;
        for (int i = 0; i < x.length; i++) {
            double e = y[i] - predecir(x[i]);
            suma += e * e;
        }
        return suma / x.length;
    }

    // Entrena sobre la tabla de verdad AND y mide el error antes y después del aprendizaje.
    public static void main(String[] args) {
        double[][] x = {{0,0},{0,1},{1,0},{1,1}};
        double[] y = {0,0,0,1};
        RedNeuronalElemental red = new RedNeuronalElemental();
        double inicial = red.error(x,y);
        for (int epoca = 0; epoca < 3000; epoca++)
            for (int i = 0; i < x.length; i++) red.ajustar(x[i], y[i], 0.5);
        double finalError = red.error(x,y);
        System.out.println("Error disminuye: " + (finalError < inicial));
        System.out.println("Error menor a 0.02: " + (finalError < 0.02));
        for (double[] entrada : x) System.out.print(red.predecir(entrada) >= 0.5 ? 1 : 0);
        System.out.println();
    }
}

// Salida esperada:
// Error disminuye: true
// Error menor a 0.02: true
// 0001
