package Caso2;

public class Principal { 

    public static void main(String[] args) { 

        Curso curso1 = new Curso("Programación Orientada a Objetos", 4); 

        EstudianteRegular estudiante1 = new EstudianteRegular("Luis Torres", 21, curso1, 500); 

        EstudianteBecado estudiante2 = new EstudianteBecado("María Rojas", 22, curso1, 500, 50); 

 

        System.out.println("=== Datos del Estudiante Regular ==="); 

        estudiante1.mostrarDatos(); 

        System.out.println("Mensualidad: S/" + estudiante1.calcularMensualidad()); 

        estudiante1.evaluar(); 

 

        System.out.println("\n=== Datos del Estudiante Becado ==="); 

        estudiante2.mostrarDatos(); 

        System.out.println("Mensualidad: S/" + estudiante2.calcularMensualidad()); 

        estudiante2.evaluar(); 

    } 

} 