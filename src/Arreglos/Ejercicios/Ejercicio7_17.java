package Arreglos.Ejercicios;
// (Tiro de dados) Escriba una aplicación para simular el tiro de dos dados. La aplicación debe utilizar un objeto
// de la clase Random una vez para tirar el primer dado, y de nuevo para tirar el segundo dado. Después debe calcularse la
// suma de los dos valores. Cada dado puede mostrar un valor entero del 1 al 6, por lo que la suma de los valores variará
// del 2 al 12, siendo 7 la suma más frecuente, mientras que 2 y 12 serán las sumas menos frecuentes. En la figura 7.30
// se muestran las 36 posibles combinaciones de los dos dados. Su aplicación debe tirar los dados 36,000 veces. Utilice
// un arreglo unidimensional para registrar el número de veces que aparezca cada una de las posibles sumas. Muestre los
// resultados en formato tabular. Determine si los totales son razonables (es decir, hay seis formas de tirar un 7, por lo que
// aproximadamente una sexta parte de los tiros deben ser 7)
public class Ejercicio7_17 {
    public static void main(String[] args) {
        final int NUM_TIRADAS = 36000;
        int[] frecuencias = new int[13]; // Índices 0 y 1 no se usan

        java.util.Random random = new java.util.Random();

        // Simular las tiradas de dados
        for (int i = 0; i < NUM_TIRADAS; i++) {
            int dado1 = 1 + random.nextInt(6); // Tira el primer dado
            int dado2 = 1 + random.nextInt(6); // Tira el segundo dado
            int suma = dado1 + dado2;
            frecuencias[suma]++;
        }

        // Mostrar los resultados
        System.out.printf("%-10s%-15s%n", "Suma", "Frecuencia");
        for (int suma = 2; suma <= 12; suma++) {
            System.out.printf("%-10d%-15d%n", suma, frecuencias[suma]);
        }
    }
    
}
