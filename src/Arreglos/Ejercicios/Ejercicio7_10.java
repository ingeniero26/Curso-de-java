package Arreglos.Ejercicios;
// (Comisión por ventas) Utilice un arreglo unidimensional para resolver el siguiente problema: una compañía paga
// a sus vendedores por comisión. Los vendedores reciben $200 por semana más el 9% de sus ventas totales de esa semana.
// Por ejemplo, un vendedor que acumule $5000 en ventas en una semana, recibirá $200 más el 9% de $5000, o un total
// de $650. Escriba una aplicación (utilizando un arreglo de contadores) que determine cuántos vendedores recibieron
// salarios en cada uno de los siguientes rangos (suponga que el salario de cada vendedor se trunca a una cantidad entera):
// a) $200-299
// b) $300-399
// c) $400-499
// d) $500-599
// e) $600-699
// f ) $700-799
// g) $800-899
// h) $900-999
// i) $1000 en adelante
// Sintetice los resultados en formato tabular.
public class Ejercicio7_10 {
    public static void main(String[] args) {
        int[] rangos = new int[9]; // Arreglo para contar vendedores en cada rango
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        String entrada;

        System.out.println("Ingrese las ventas totales de los vendedores (o 'fin' para terminar):");

        while (true) {
            System.out.print("Ventas del vendedor: ");
            entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("fin")) {
                break; // Salir del bucle si el usuario escribe 'fin'
            }

            try {
                double ventas = Double.parseDouble(entrada);
                double salario = 200 + 0.09 * ventas;
                int salarioEntero = (int) salario;

                if (salarioEntero >= 1000) {
                    rangos[8]++;
                } else {
                    int indice = (salarioEntero - 200) / 100;
                    if (indice >= 0 && indice < 8) {
                        rangos[indice]++;
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número válido o 'fin' para terminar.");
            }
        }

        // Mostrar resultados
        System.out.println("\nRango de salarios\tNúmero de vendedores");
        System.out.println("----------------------------------------------");
        for (int i = 0; i < rangos.length; i++) {
            String rango;
            if (i == 8) {
                rango = "$1000 en adelante";
            } else {
                rango = String.format("$%d-%d", 200 + i * 100, 299 + i * 100);
            }
            System.out.printf("%-20s\t%d%n", rango, rangos[i]);
        }

        scanner.close();
    }
    
}
