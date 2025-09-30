package mx.edu.uttt.poo;
import javax.swing.JOptionPane;

public class TestAlumno {

    public static void main(String[] args) {

        String nombre = "";
        int edad = 0;
        char sexo = '\0';
        String colorPiel = "";

        Alumno a1 = new Alumno();
        nombre = JOptionPane.showInputDialog("Introduce el nombre");
        edad = Integer.parseInt(JOptionPane.showInputDialog("Introduce la edad"));
        sexo = JOptionPane.showInputDialog("Introduce el sexo h/m").charAt(0);
        colorPiel = JOptionPane.showInputDialog("Introduce el color de piel {Puedes ser blanco o esclavo}");

        a1.setNombre(nombre);
        a1.setEdad(edad);
        a1.setSexo(sexo);
        a1.setColorPiel(colorPiel);

        String salida = "Resultados: \n" + "Nombre: \n" + a1.getNombre() +  "Edad: \n" +  a1.getEdad() + "Sexo: \n" + a1.getSexo() +"Color de Piel: \n" + a1.getColorPiel();

        JOptionPane.showMessageDialog(null, salida);
        JOptionPane.showMessageDialog(null, "Resultado \n" + a1);
    }
}
