package estadistica;

import java.util.Arrays;

public class DatosAgrupados {

    public static void main(String[] args) {
        // --- DATASET DE EJEMPLO (31 datos) ---
        double[] datos = {25, 27, 29, 30, 31, 34, 35, 36, 37, 38,
                          43, 44, 45, 46, 47, 48, 49, 50, 52, 53,
                          54, 55, 56, 61, 62, 63, 65, 66, 70, 74, 78};

        int n = datos.length;
        Arrays.sort(datos);

        double min = datos[0];
        double max = datos[n - 1];
        double rango = max - min;

        // --- Número de clases (Fórmula de Sturges) ---
        int k = (int) Math.ceil(1 + 3.322 * Math.log10(n));

        // --- Amplitud de clase ---
        double amplitud = Math.ceil(rango / k);

        System.out.println("===== CLASIFICACIÓN DE DATOS AGRUPADOS =====");
        System.out.printf("Cantidad de datos (n): %d%n", n);
        System.out.printf("Valor mínimo: %.2f%n", min);
        System.out.printf("Valor máximo: %.2f%n", max);
        System.out.printf("Rango: %.2f%n", rango);
        System.out.printf("Número de clases (k): %d%n", k);
        System.out.printf("Amplitud: %.2f%n%n", amplitud);

        // --- Arreglos para cada clase ---
        double[] limiteInf = new double[k];
        double[] limiteSup = new double[k];
        double[] puntoMedio = new double[k];
        int[] f = new int[k];
        int[] fa = new int[k];
        double[] fr = new double[k];
        double[] fra = new double[k];

        // --- Construir límites de clase ---
        limiteInf[0] = min;
        limiteSup[0] = limiteInf[0] + amplitud - 1;

        for (int i = 1; i < k; i++) {
            limiteInf[i] = limiteSup[i - 1] + 1;
            limiteSup[i] = limiteInf[i] + amplitud - 1;
        }

        // --- Calcular frecuencias ---
        for (double dato : datos) {
            for (int i = 0; i < k; i++) {
                if (dato >= limiteInf[i] && dato <= limiteSup[i]) {
                    f[i]++;
                    break;
                }
            }
        }

        // --- Calcular valores acumulados y relativos ---
        int acum = 0;
        double acumFr = 0;

        System.out.printf("%-6s %-15s %-10s %-10s %-10s %-10s %-10s%n",
                "Clase", "Límite de clase", "f", "Xc", "Fa", "fr", "fra");

        for (int i = 0; i < k; i++) {
            puntoMedio[i] = (limiteInf[i] + limiteSup[i]) / 2.0;
            acum += f[i];
            fa[i] = acum;
            fr[i] = (double) f[i] / n;
            acumFr += fr[i];
            fra[i] = acumFr;

            System.out.printf("%-6d %.0f - %.0f   %-10d %-10.2f %-10d %-10.2f %-10.2f%n",
                    (i + 1), limiteInf[i], limiteSup[i], f[i], puntoMedio[i], fa[i], fr[i], fra[i]);
        }

        // --- Calcular medidas de tendencia central ---

        // MEDIA
        double suma = 0;
        for (int i = 0; i < k; i++) {
            suma += puntoMedio[i] * f[i];
        }
        double media = suma / n;

        // MEDIANA
        int posicion = n / 2;
        int claseMediana = 0;
        for (int i = 0; i < k; i++) {
            if (fa[i] >= posicion) {
                claseMediana = i;
                break;
            }
        }

        double Li = limiteInf[claseMediana];
        double FAnterior = (claseMediana == 0) ? 0 : fa[claseMediana - 1];
        double fm = f[claseMediana];
        double mediana = Li + ((posicion - FAnterior) / fm) * amplitud;

        // MODA
        int claseModa = 0;
        for (int i = 1; i < k; i++) {
            if (f[i] > f[claseModa]) claseModa = i;
        }

        double f1 = (claseModa == 0) ? 0 : f[claseModa] - f[claseModa - 1];
        double f2 = (claseModa == k - 1) ? 0 : f[claseModa] - f[claseModa + 1];
        double moda = limiteInf[claseModa] + (f1 / (f1 + f2)) * amplitud;

        // --- Mostrar resultados finales ---
        System.out.println("\n===== MEDIDAS DE TENDENCIA CENTRAL =====");
        System.out.printf("Media (promedio): %.2f%n", media);
        System.out.printf("Mediana: %.2f%n", mediana);
        System.out.printf("Moda: %.2f%n", moda);
    }
}
