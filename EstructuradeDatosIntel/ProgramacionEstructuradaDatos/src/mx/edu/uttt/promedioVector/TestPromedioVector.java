package mx.edu.uttt.promedioVector;

import javax.swing.*;

public class TestPromedioVector {
    public static void main(String[] args) {
        int tamanio = Integer.parseInt(JOptionPane.showInputDialog("Introduce el número de valores"));
        PromedioVector pv = new PromedioVector(tamanio);

        boolean sentinel = true;
        do {
            String opcion = JOptionPane.showInputDialog(menu());
            switch (opcion) {
                case "1":
                    double valor = Double.parseDouble(JOptionPane.showInputDialog("Introduce un valor"));
                    pv.llenarValor(new Promedio(valor));
                    break;
                case "2":
                    JOptionPane.showMessageDialog(null, pv.imprimir());
                    break;
                case "3":
                    JOptionPane.showMessageDialog(null, "Promedio: " + pv.calcularPromedio() +
                            "\n" + pv.mayoresPromedio());
                    break;
                case "4":
                    sentinel = false;
                    JOptionPane.showMessageDialog(null, "Fin del programa");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida");
            }
        } while (sentinel);
    }

    public static String menu() {
        return "Menú Principal\n" +
                "1) Agregar valor\n" +
                "2) Imprimir valores\n" +
                "3) Calcular promedio y mayores\n" +
                "4) Salir\n" +
                "Elige una opción: ";
    }
}
