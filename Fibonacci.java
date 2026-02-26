import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args){

        // Declarar Scanner y variables
        Scanner sc = new Scanner(System.in);
        int numero;

        System.out.println("--- Bienvenido a la secuencia Fibonacci ---");
        System.out.println("Ingrese la cantidad de numeros: ");
        System.out.println("Digite 0 para salir de la secuencia");
        numero = sc.nextInt();  

        while(numero != 0){

            int[] fib = new int[numero];  // Crear arreglo

            // Valores iniciales
            if (numero > 1) fib[1] = 1;
            if (numero > 2) fib[2] = 2;
            
            // Ciclo para generar la secuencia
            for (int i = 2; i < numero; i++){
                fib[i] = fib[i - 1] + fib[i - 2];
            }

            // Mostrar resultados
            System.out.println("Secuencia:");
            for (int i = 1; i < numero; i++){
                System.out.print(fib[i] + " ");
            }

            System.out.println("\nDigite otra cantidad (0 para salir):");
            numero = sc.nextInt();
        }

        System.out.println("Programa finalizado.");
        sc.close();
    }
}