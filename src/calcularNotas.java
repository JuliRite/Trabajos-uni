import javax.swing.JOptionPane;

public class calcularNotas {

    public static void main(String[] args) {

        int cantidad = Integer.parseInt(JOptionPane.showInputDialog(
                "¿Cuántas notas desea ingresar?"));

        double[] notas = pedirNotas(cantidad);
        double promedio = calcularPromedioNotas(notas);
        double mayorNota = calcularMayorNota(notas);
        double menorNota = calcularMenorNota(notas);
        int notasAltas = contarNotasAltas(notas);

        String notaMayor = "";
        String notaMenor = "";
        JOptionPane.showMessageDialog(null,
                "El promedio de notas es: " + promedio +
                        " y la nota mas grande es: " + notaMayor +
                        " y la nota mas pequeña es: " + notaMenor +
                        " y hay " + notasAltas + " notas mayores a 4.0");

    }

    private static double calcularPromedioNotas(double[] notas) {
        return 0;
    }

    public static double[] pedirNotas(int cantidad) {
        double[] notas = new double[cantidad];

        for (int i = 0; i < notas.length; i++) {
            notas[i] = Double.parseDouble(
                    JOptionPane.showInputDialog("Ingresa la nota #" + (i + 1) + " maxima nota = 5.0")
            );
        }

        return notas;
    }

    public static double calcularMayorNota(double[] notas) {
        double mayorNota = notas[0];
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > mayorNota) {
                mayorNota = notas[i];
            }
        }
        return mayorNota;
    }

    public static double calcularMedia(double[] notas) {
        double suma = 0.0;

        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }

        return suma / notas.length;
    }

    public static double calcularMenorNota(double[] notas) {
        double menorNota = notas[0];
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < menorNota) {
                menorNota = notas[i];
            }
        }
        return menorNota;
    }

    public static int contarNotasAltas(double[] notas) {
        int contador = 0;

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > 4.0) {
                contador++;
            }
        }

        return contador;
    }
}
