package Caso1;

public class Autor {
    private String nombre;
    private String apellido;
    private int anoNacimiento;

    public Autor(String nombre, String apellido, int anoNacimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.anoNacimiento = anoNacimiento;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public String toString() {
        return nombre + " " + apellido + " (Nacimiento: " + anoNacimiento + ")";
    }
}