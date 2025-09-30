package mx.edu.uttt.promedioVector;

import javax.swing.*;

public class PromedioVector {
    private Promedio[] valores;

    public PromedioVector(int tamanio) {
        if (tamanio > 0) {
            this.valores = new Promedio[tamanio];
        } else {
            this.valores = new Promedio[1];
        }
    }

    public void llenarValor(Promedio promedio) {
        for (int i = 0; i < valores.length; i++) {
            if (valores[i] == null) {
                valores[i] = promedio;
                break;
            }
        }
    }

    public double calcularPromedio() {
        double suma = 0;
        int contador = 0;
        for (Promedio p : valores) {
            if (p != null) {
                suma += p.getValor();
                contador++;
            }
        }
        return contador > 0 ? suma / contador : 0;
    }

    public String mayoresPromedio() {
        double prom = calcularPromedio();
        String salida = "Valores mayores al promedio (" + prom + "):\n";
        for (Promedio p : valores) {
            if (p != null && p.getValor() > prom) {
                salida += p.toString() + "\n";
            }
        }
        return salida;
    }

    public String imprimir() {
        String salida = "Lista de valores:\n";
        for (Promedio p : valores) {
            if (p != null) salida += p.toString() + "\n";
        }
        return salida;
    }
}
