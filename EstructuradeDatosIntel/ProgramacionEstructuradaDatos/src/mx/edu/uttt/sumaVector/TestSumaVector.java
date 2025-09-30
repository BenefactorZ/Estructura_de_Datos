package mx.edu.uttt.sumaVector;

import javax.swing.*;

public class TestSumaVector {
    public static void main(String[] args) {
        int tamanio = Integer.parseInt(JOptionPane.showInputDialog("Introduce el tamaño de los vectores"));
        SumaVector sv = new SumaVector(tamanio);

        boolean sentinel = true;
        do {
            String opcion = JOptionPane.showInputDialog(menu());
            switch (opcion) {
                case "1":
                    for (int i = 0; i < tamanio; i++) {
                        int valorA = Integer.parseInt(JOptionPane.showInputDialog("Introduce el valor " + (i+1) + " del vector A"));
                        int valorB = Integer.parseInt(JOptionPane.showInputDialog("Introduce el valor " + (i+1) + " del vector B"));
                        sv.setValorA(i, new Suma(valorA));
                        sv.setValorB(i, new Suma(valorB));
                    }
                    break;
                case "2":
                    sv.calcularSuma();
                    JOptionPane.showMessageDialog(null, sv.imprimir());
                    break;
                case "3":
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
                "1) Llenar vectores\n" +
                "2) Calcular suma\n" +
                "3) Salir\n" +
                "Elige una opción: ";
    }
}
