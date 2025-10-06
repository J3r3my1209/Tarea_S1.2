import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        System.out.println("Ingrese la primera nota: ");
        double n1 = sc.nextDouble();

        System.out.println("Ingrese la segunda nota: ");
        double n2 = sc.nextDouble();

        System.out.println("Ingrese la tercera nota ");
        double n3 = sc.nextDouble();

        double promedio = (n1 + n2 + n3 ) / 3;

        System.out.println("\nEstudiante: " +nombre);
        System.out.println("Promedio: " +promedio);

        if (promedio>=7){
            System.out.println("Estado: Aprobado");
        }else {
        System.out.println("Estado: Reprobado");
        }
        sc.close();
    }
}
