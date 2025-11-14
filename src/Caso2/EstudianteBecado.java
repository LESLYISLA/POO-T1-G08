package Caso2;

public class EstudianteBecado extends Estudiante { 

    private double porcentajeBeca; 

    private double costoBase; 

 

    public EstudianteBecado(String nombre, int edad, Curso curso, double costoBase, double porcentajeBeca) { 

        super(nombre, edad, curso); 

        this.costoBase = costoBase; 

        this.porcentajeBeca = porcentajeBeca; 

    } 

 

    @Override 

    public double calcularMensualidad() { 

        return costoBase - (costoBase * porcentajeBeca / 100); 

    } 

 

    @Override 

    public void evaluar() { 

        System.out.println(nombre + " fue evaluado como estudiante destacado con beca del " + porcentajeBeca + "%"); 

    } 

} 