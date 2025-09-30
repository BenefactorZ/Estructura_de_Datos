package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class ProductoVector {

    private Producto[] productos;
    private final int TAMANIO = 2;

    // Constructor por defecto
    public ProductoVector() {
        this.productos = new Producto[this.TAMANIO];
    }

    // Constructor con tamaño personalizado
    public ProductoVector(int tamanio) {
        if (tamanio <= 0) {
            this.productos = new Producto[this.TAMANIO];
        } else {
            this.productos = new Producto[tamanio];
        }
    }

    // Agregar un producto al vector
    public void llenarAreglo(Producto producto) {
        if (estalleno()) {
            JOptionPane.showMessageDialog(null, "El Vector Esta Lleno");
        } else {
            this.productos[buscarPosicion()] = producto;
        }
    }

    // Buscar posición libre en el vector
    private int buscarPosicion() {
        for (int i = 0; i < this.productos.length; i++) {
            if (this.productos[i] == null) {
                return i;
            }
        }
        return -1;
    }

    // Verificar si el vector está lleno
    public boolean estalleno() {
        for (Producto producto : this.productos) {
            if (producto == null) {
                return false;
            }
        }
        return true;
    }

    // Imprimir los productos con su importe
    public String imprimir() {
        String salida = "Lista de Productos \n";
        for (int i = 0; i < this.productos.length; i++) {
            if (this.productos[i] != null) {
                salida += this.productos[i].toString() +
                        "\n Importe: " + (productos[i].getPrecio() * productos[i].getStcok()) +
                        "\n ------------------------------ \n";
            }
        }
        return salida;
    }

    // Metodo buscar
    public Producto buscarp(String nombre) {
        for (Producto producto : this.productos) {
            if (producto != null && producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null;
    }

    // Metodo eliminar
    public boolean eliminarp(String nombre) {
        for (int i = 0; i < this.productos.length; i++) {
            Producto encontrado = buscarp(nombre);
            if (encontrado != null && this.productos[i] == encontrado) {
                this.productos[i] = null;
                return true;
            }
        }
        return false;
    }

    //Metodo modificar
    public boolean modificarp(String nombre, String nuevoNombre, int nuevoStock, double nuevoPrecio) {
        Producto encontrado = buscarp(nombre);
        if (encontrado != null) {
            encontrado.setNombre(nuevoNombre);
            encontrado.setStcok(nuevoStock);
            encontrado.setPrecio(nuevoPrecio);
            return true;
        }
        return false;
    }
}

