package Caso2;

public abstract class Estudiante implements Evaluable { 

    protected String nombre; 

    protected int edad; 

    protected Curso curso; 

 

    public Estudiante(String nombre, int edad, Curso curso) { 

        this.nombre = nombre; 

        this.edad = edad; 

        this.curso = curso; 

    } 

 

    public abstract double calcularMensualidad(); 

 

    public void mostrarDatos() { 

        System.out.println("Nombre: " + nombre); 

        System.out.println("Edad: " + edad); 

        System.out.println("Curso: " + curso.getNombreCurso()); 

    } 

} 