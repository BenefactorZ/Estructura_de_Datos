package mx.edu.uttt.sumaVector;

public class Suma {
    private int valor;

    public Suma() {
        this.valor = 0;
    }

    public Suma(int valor) {
        this.setValor(valor);
    }

    public int getValor() {
        return this.valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Valor: " + getValor();
    }
}
