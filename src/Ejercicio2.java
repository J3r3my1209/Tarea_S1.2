import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int ContadordePares = 0;

            System.out.println("Cuantos números se van a ingresar? (Escribe solo el número): ");
            int cantidad = sc.nextInt();

            for (int i = 1; i  <= cantidad; i++ ){
                System.out.println("Ingrese el numero " + i + ":");
                int numero = sc.nextInt();
                if (numero %2 == 0){
                    ContadordePares++;
                }
            }
            System.out.println("Cantidad de números pares ingresados: " +ContadordePares);
            sc.close();

    }
}
