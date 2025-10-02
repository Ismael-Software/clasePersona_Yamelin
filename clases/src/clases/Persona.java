package clases;

import java.util.Scanner;

public class Persona {
    String nombre;
    String aPaterno;
    int edad;
    
    Persona(String nom, String apellido, int eda){
        this.nombre = nom;
        this.aPaterno = apellido;
        this.edad = eda;
    }
    
    void saludar() {
        System.out.println("    Hola!!");
    }
    
    void mostrarInfo() {
        System.out.println("    Nombre: " + this.nombre + "\n    Apellido: " + this.aPaterno + "\n    Edad: " + this.edad);
    }
    
    void comer() {
        System.out.println("    Estoy comiendo");
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Profesor
        System.out.println("--- Profesor ---");
        System.out.print("Nombre del profesor: ");
        String nombreProfesor = sc.nextLine();
        System.out.print("Apellido del profesor: ");
        String apellidoProfesor = sc.nextLine();
        System.out.print("Edad del profesor: ");
        int edadProfesor = sc.nextInt();
        sc.nextLine(); 
        
        Persona profesor = new Persona(nombreProfesor, apellidoProfesor, edadProfesor);
        profesor.saludar();
        profesor.mostrarInfo();
        profesor.comer();
        
        // Alumno
        System.out.println("\n--- Alumno ---");
        System.out.print("Nombre del alumno: ");
        String nombreAlumno = sc.nextLine();
        System.out.print("Apellido del alumno: ");
        String apellidoAlumno = sc.nextLine();
        System.out.print("Edad del alumno: ");
        int edadAlumno = sc.nextInt();
        sc.nextLine(); 
        
        Persona alumno = new Persona(nombreAlumno, apellidoAlumno, edadAlumno);
        alumno.saludar();
        alumno.mostrarInfo();
        alumno.comer();
        
        // Vendedor
        System.out.println("\n--- Vendedor ---");
        System.out.print("Nombre del vendedor: ");
        String nombreVendedor = sc.nextLine();
        System.out.print("Apellido del vendedor: ");
        String apellidoVendedor = sc.nextLine();
        System.out.print("Edad del vendedor: ");
        int edadVendedor = sc.nextInt();
        
        Persona vendedor = new Persona(nombreVendedor, apellidoVendedor, edadVendedor);
        vendedor.saludar();
        vendedor.mostrarInfo();
        vendedor.comer();
        
        //Chofer
        System.out.println("\n--- Chofer ---");
        System.out.println("Nombre del chofer: ");
        String nombreChofer = sc.nextLine();
        System.out.println("Aoellido del chofer: ");
        String apellidoChofer = sc.nextLine();
        System.out.println("Edad del chofer: ");
        int edadChofer = sc.nextInt();
        
        Persona chofer = new Persona(nombreChofer, apellidoChofer, edadChofer);
        chofer.saludar();
        chofer.mostrarInfo();
        chofer.comer();
        
        sc.close();
    }
}