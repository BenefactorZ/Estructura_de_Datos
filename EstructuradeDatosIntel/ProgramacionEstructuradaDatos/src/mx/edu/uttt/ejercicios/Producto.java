package mx.edu.uttt.ejercicios;
//Utilizando arreglos, vectors, almacenar productos que contienen nombre, stock y
//precio y deben cacular el importe, cada uno de los productos deben de ser almacenados en el vector,
//deben de solicitar el numero de productos a almacenar, orientado a opjetos

import java.util.Scanner;

public class Producto {

    private String nombre;
    private int stcok;
    private double precio;


    public Producto() {
        this.nombre = "Sin Nombre";
    }

    public Producto(String nombre, int stcok, double precio) {
        this.setNombre(nombre);
        this.setStcok(stcok);
        this.setPrecio(precio);
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre.toUpperCase();
    }

    public int getStcok() {
        return this.stcok;
    }

    public void setStcok(int stcok) {
        if (stcok >= 0) this.stcok = stcok;
    }

    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double precio) {
        if (precio>=0.0) this.precio = precio;
    }


    @Override
    public String toString() {
        return "Nombre Producto: " + getNombre() +
                "\n Stock: " + getStcok() +
                "\n Precio: " + getPrecio();
    }

}
