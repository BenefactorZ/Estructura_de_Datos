package mx.edu.uttt.promedioVector;

public class Promedio {
    private double valor;

    public Promedio() {
        this.valor = 0.0;
    }

    public Promedio(double valor) {
        this.setValor(valor);
    }

    public double getValor() {
        return this.valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Valor: " + getValor();
    }
}
