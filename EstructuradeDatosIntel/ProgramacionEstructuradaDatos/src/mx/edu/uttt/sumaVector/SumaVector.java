package mx.edu.uttt.sumaVector;

import javax.swing.*;

public class SumaVector {
    private Suma[] vectorA;
    private Suma[] vectorB;
    private Suma[] vectorC;

    public SumaVector(int tamanio) {
        if (tamanio > 0) {
            vectorA = new Suma[tamanio];
            vectorB = new Suma[tamanio];
            vectorC = new Suma[tamanio];
        } else {
            vectorA = new Suma[1];
            vectorB = new Suma[1];
            vectorC = new Suma[1];
        }
    }

    public void setValorA(int indice, Suma numero) {
        vectorA[indice] = numero;
    }

    public void setValorB(int indice, Suma numero) {
        vectorB[indice] = numero;
    }

    public void calcularSuma() {
        for (int i = 0; i < vectorC.length; i++) {
            if (vectorA[i] != null && vectorB[i] != null) {
                vectorC[i] = new Suma(vectorA[i].getValor() + vectorB[i].getValor());
            }
        }
    }

    public String imprimir() {
        String salida = "Resultados de la suma de vectores:\n";
        for (int i = 0; i < vectorC.length; i++) {
            if (vectorC[i] != null) {
                salida += vectorA[i].getValor() + " + " +
                        vectorB[i].getValor() + " = " +
                        vectorC[i].getValor() + "\n";
            }
        }
        return salida;
    }
}
