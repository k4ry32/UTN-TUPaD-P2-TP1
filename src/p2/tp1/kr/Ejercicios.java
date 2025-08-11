package p2.tp1.kr;

import java.util.Scanner;

/**
 *
 * @author kary
 */
public class Ejercicios {
    
    public void ejercicio3 () {
        String nombre = "Karina";
        int edad = 33;
        double altura = 1.52;
        boolean estudiante = true;
        
        System.out.println(nombre);
        System.out.println(edad);
        System.out.println(altura);
        System.out.println(estudiante);
    }
    
    public void ejercicio4 () {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Ingresa tu nombre: ");
        String nombre = input.nextLine();
        System.out.print("Edad: ");
        int edad = Integer.parseInt(input.nextLine());
        
        System.out.println("Hola " + nombre + ", tienes " + edad + " años.");
    }
    
    public void ejercicio5 () {
        Scanner input = new Scanner(System.in);
        int suma, resta, multiplicacion;
        double division;
        
        System.out.println("Ingresa dos numeros");
        System.out.print("Numero 1: ");
        int n1 = Integer.parseInt(input.nextLine());
        System.out.print("Numero 2: ");
        int n2 = Integer.parseInt(input.nextLine());
        
        suma = n1 + n2;
        resta = n1 - n2;
        multiplicacion = n1 * n2;
        division = n1 * 1.0 / n2 * 1.0;
        
        System.out.println(n1 + " + " + n2 + " = " + suma);
        System.out.println(n1 + " - " + n2 + " = " + resta);
        System.out.println(n1 + " x " + n2 + " = " + multiplicacion);
        System.out.println(n1 + " / " + n2 + " = " + division);
    }
    
    public void ejercicio6 () {
        System.out.println("Nombre: Juan Pérez\nEdad: 30 años\nDirección: \"Calle Falsa 123\"");
    }
    
    public void ejercicio8 () {
        Scanner input = new Scanner(System.in);
        double resultado;
        
        System.out.println("Ingresa dos numeros");
        System.out.print("Numero 1: ");
        //int n1 = Integer.parseInt(input.nextLine());
        double n1 = Integer.parseInt(input.nextLine());
        System.out.print("Numero 2: ");
        //int n2 = Integer.parseInt(input.nextLine());
        double n2 = Integer.parseInt(input.nextLine());
        
        resultado = n1 / n2;
        
        System.out.println(n1 + " / " + n2 + " = " + resultado);
    }
}
