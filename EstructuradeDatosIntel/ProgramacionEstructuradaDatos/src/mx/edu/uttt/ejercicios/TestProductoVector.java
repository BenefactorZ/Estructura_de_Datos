package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class TestProductoVector {
    public static void main(String[] args) {
        iniciar();
    }

    public static void iniciar() {
        int tamanio = Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero de productos"));
        ProductoVector pv = new ProductoVector(tamanio);

        String opcion = "";
        boolean sentinel = true;

        do {
            opcion = JOptionPane.showInputDialog(menu());

            switch (opcion) {
                case "1": // Agregar producto
                    if (!pv.estalleno())
                        pv.llenarAreglo(llenarProducto());
                    else
                        JOptionPane.showMessageDialog(null, "El vector está lleno");
                    break;

                case "2": // Imprimir productos
                    JOptionPane.showMessageDialog(null, pv.imprimir());
                    break;

                case "3": // Eliminar producto
                    String nombreE = JOptionPane.showInputDialog("Introduce el nombre del producto a eliminar");
                    if (pv.eliminarp(nombreE))
                        JOptionPane.showMessageDialog(null, "Producto eliminado");
                    else
                        JOptionPane.showMessageDialog(null, "Producto no encontrado");
                    break;

                case "4": // Buscar producto
                    String nombreB = JOptionPane.showInputDialog("Introduce el nombre del producto a buscar");
                    Producto encontrado = pv.buscarp(nombreB);
                    if (encontrado != null)
                        JOptionPane.showMessageDialog(null, "Producto encontrado:\n" + encontrado.toString());
                    else
                        JOptionPane.showMessageDialog(null, "Producto no encontrado");
                    break;

                case "5": // Modificar producto
                    String nombreM = JOptionPane.showInputDialog("Introduce el nombre del producto a modificar");
                    String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre del producto");
                    int nuevoStock = Integer.parseInt(JOptionPane.showInputDialog("Nuevo stock"));
                    double nuevoPrecio = Double.parseDouble(JOptionPane.showInputDialog("Nuevo precio"));
                    if (pv.modificarp(nombreM, nuevoNombre, nuevoStock, nuevoPrecio))
                        JOptionPane.showMessageDialog(null, "Producto modificado");
                    else
                        JOptionPane.showMessageDialog(null, "Producto no encontrado");
                    break;

                case "6": // Salir
                    sentinel = false;
                    JOptionPane.showMessageDialog(null, "Gracias por usar el programa");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida");
            }
        } while (sentinel);
    }

    public static String menu() {
        return "Menu Principal \n" +
                "1) Agregar Producto\n" +
                "2) Imprimir Productos\n" +
                "3) Eliminar Producto\n" +
                "4) Buscar Producto\n" +
                "5) Modificar Producto\n" +
                "6) Salir\n" +
                "Elegir Opcion: ";
    }

    public static Producto llenarProducto() {
        Producto producto = new Producto();
        String nombre = JOptionPane.showInputDialog("Introduce el nombre del producto");
        int stock = Integer.parseInt(JOptionPane.showInputDialog("Introduce las existencias del producto"));
        double precio = Double.parseDouble(JOptionPane.showInputDialog("Introduce el Precio"));
        producto.setNombre(nombre);
        producto.setStcok(stock);
        producto.setPrecio(precio);
        return producto;
    }
}

