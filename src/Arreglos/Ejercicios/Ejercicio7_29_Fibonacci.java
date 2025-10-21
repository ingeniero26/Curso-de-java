package Arreglos.Ejercicios;
// (Serie de Fibonacci) La serie de Fibonacci
// 0, 1, 1, 2, 3, 5, 8, 13, 21, ...
// empieza con los términos 0 y 1, y tiene la propiedad de que cada término sucesivo es la suma de los dos términos
// anteriores.
// a) Escriba un método llamado fibonacci( n ) que calcule el enésimo número de Fibonacci. Incorpore este
// método en una aplicación que permita al usuario introducir el valor de n.
// b) Determine el número de Fibonacci más grande que puede imprimirse en su sistema.
// c) Modifique la aplicación que escribió en la parte (a), de manera que utilice double en vez de int para calcu-
// lar y devolver números de Fibonacci, y utilice esta aplicación modifi cada para repetir la parte (b).

public class Ejercicio7_29_Fibonacci {
    public static void main(String[] args) {
        // Parte a: Calcular el enésimo número de Fibonacci, quiero  que el usuario ingrese el numero   
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Ingrese un entero no negativo n para calcular Fibonacci(n): ");
        int n;
        if (scanner.hasNextInt()) {
            n = scanner.nextInt();
            if (n < 0) {
                System.out.println("Entrada negativa. Por favor ingrese un entero no negativo.");
                scanner.close();
                return;
            }
        } else {
            System.out.println("Entrada inválida. Se esperaba un entero.");
            scanner.close();
            return;
        }

        System.out.printf("El %dº número de Fibonacci es: %d%n", n, fibonacci(n));

        // Parte b: Encontrar el número de Fibonacci más grande que puede imprimirse en el sistema
        int i = 0;
        while (true) {
            long fib = fibonacci(i);
            if (fib < 0) { // Desbordamiento
                break;
            }
            System.out.printf("Fibonacci(%d) = %d%n", i, fib);
            i++;
        }
        System.out.printf("El número de Fibonacci más grande que puede imprimirse es Fibonacci(%d) = %d%n", i - 1, fibonacci(i - 1));

        // Parte c: Usar double para calcular números de Fibonacci
        i = 0;
        while (true) {
            double fib = fibonacciDouble(i);
            if (Double.isInfinite(fib)) { // Desbordamiento
                break;
            }
            System.out.printf("Fibonacci(double)(%d) = %.0f%n", i, fib);
            i++;
        }
        System.out.printf("El número de Fibonacci más grande que puede imprimirse con double es Fibonacci(double)(%d) = %.0f%n", i - 1, fibonacciDouble(i - 1));
    }

    public static long fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        long a = 0, b = 1, c = 0;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return c;
    }

    public static double fibonacciDouble(int n) {
        if (n == 0) return 0.0;
        if (n == 1) return 1.0;
        double a = 0.0, b = 1.0, c = 0.0;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return c;
    }
    
}
