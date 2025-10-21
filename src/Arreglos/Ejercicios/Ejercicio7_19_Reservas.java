package Arreglos.Ejercicios;
// (Sistema de reservaciones de una aerolínea) Una pequeña aerolínea acaba de comprar una computadora para su
// nuevo sistema de reservaciones automatizado. Se le ha pedido a usted que desarrolle el nuevo sistema. Usted escribirá
// una aplicación para asignar asientos en cada vuelo del único avión de la aerolínea (capacidad: 10 asientos).
// Su aplicación debe mostrar las siguientes alternativas: Por favor escriba 1 para Primera Clase y Por favor
// escriba 2 para Economico. Si el usuario escribe 1, su aplicación debe asignarle un asiento en la sección de primera
// clase (asientos 1 a 5). Si el usuario escribe 2, su aplicación debe asignarle un asiento en la sección económica (asientos
// 6 a 10). Su aplicación deberá entonces imprimir un pase de abordaje, indicando el número de asiento de la persona y
// si se encuentra en la sección de primera clase o clase económica del avión.
// Use un arreglo unidimensional del tipo primitivo boolean para representar la tabla de asientos del avión. Inicialice
// todos los elementos del arreglo con false para indicar que todos los asientos están vacíos. A medida que se asigne cada
// asiento, establezca los elementos correspondientes del arreglo en true para indicar que ese asiento ya no está disponible.
// Su aplicación nunca deberá asignar un asiento que ya haya sido asignado. Cuando esté llena la sección económi-
// ca, su programa deberá preguntar a la persona si acepta ser colocada en la sección de primera clase (y viceversa). Si la
// persona acepta, haga la asignación de asiento apropiada. Si no acepta, imprima el mensaje "El proximo vuelo sale
// en 3 horas"
public class Ejercicio7_19_Reservas {
    public static void main(String[] args) {
        boolean[] asientos = new boolean[10]; // false indica asiento libre, true indica asiento ocupado
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int opcion;

        while (true) {
            System.out.print("Por favor escriba 1 para Primera Clase y 2 para Economico (0 para salir): ");
            opcion = scanner.nextInt();

            if (opcion == 0) {
                break; // Salir del programa
            }

            if (opcion == 1) {
                if (!asignarAsiento(asientos, 0, 4)) {
                    System.out.print("Primera clase llena. ¿Acepta ser colocado en Economico? (s/n): ");
                    char respuesta = scanner.next().charAt(0);
                    if (respuesta == 's' || respuesta == 'S') {
                        asignarAsiento(asientos, 5, 9);
                    } else {
                        System.out.println("El proximo vuelo sale en 3 horas.");
                    }
                }
            } else if (opcion == 2) {
                if (!asignarAsiento(asientos, 5, 9)) {
                    System.out.print("Economico lleno. ¿Acepta ser colocado en Primera Clase? (s/n): ");
                    char respuesta = scanner.next().charAt(0);
                    if (respuesta == 's' || respuesta == 'S') {
                        asignarAsiento(asientos, 0, 4);
                    } else {
                        System.out.println("El proximo vuelo sale en 3 horas.");
                    }
                }
            } else {
                System.out.println("Opción inválida. Intente de nuevo.");
            }
        }
        scanner.close();
    }

    public static boolean asignarAsiento(boolean[] asientos, int inicio, int fin) {
        for (int i = inicio; i <= fin; i++) {
            if (!asientos[i]) { // Asiento libre
                asientos[i] = true; // Marcar asiento como ocupado
                System.out.printf("Pase de abordaje: Asiento %d - %s%n", i + 1, (inicio == 0) ? "Primera Clase" : "Economico");
                return true;
            }
        }
        return false; // No hay asientos disponibles en esta sección
    }
    
}
