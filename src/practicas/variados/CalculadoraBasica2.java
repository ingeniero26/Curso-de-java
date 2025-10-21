package practicas.variados;
// programa de calculadora basica (suma, resta, multiplicacion, division,
// potenciacion, raiz cuadrada, logaritmo, seno, coseno, tangente)

public class CalculadoraBasica2 {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Ingrese el primer numero: ");
        double num1 = scanner.nextDouble();

        System.out.print("Ingrese el segundo numero: ");
        double num2 = scanner.nextDouble();

        System.out.println("Seleccione la operacion:");
        System.out.println("1. Suma (+)");
        System.out.println("2. Resta (-)");
        System.out.println("3. Multiplicacion (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Potenciacion (^)");
        System.out.println("6. Raiz Cuadrada (√)");
        System.out.println("7. Logaritmo (log)");
        System.out.println("8. Seno (sin)");
        System.out.println("9. Coseno (cos)");
        System.out.println("10. Tangente (tan)");

        int opcion = scanner.nextInt();
        double resultado = 0;

        switch (opcion) {
            case 1:
                resultado = num1 + num2;
                System.out.printf("Resultado: %.2f + %.2f = %.2f%n", num1, num2, resultado);
                break;
            case 2:
                resultado = num1 - num2;
                System.out.printf("Resultado: %.2f - %.2f = %.2f%n", num1, num2, resultado);
                break;
            case 3:
                resultado = num1 * num2;
                System.out.printf("Resultado: %.2f * %.2f = %.2f%n", num1, num2, resultado);
                break;
            case 4:
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.printf("Resultado: %.2f / %.2f = %.2f%n", num1, num2, resultado);
                } else {
                    System.out.println("Error: Division por cero no es permitida.");
                }
                break;
            case 5:
                resultado = Math.pow(num1, num2);
                System.out.printf("Resultado: %.2f ^ %.2f = %.2f%n", num1, num2, resultado);
                break;
            case 6:
                if (num1 >= 0) {
                    resultado = Math.sqrt(num1);
                    System.out.printf("Resultado: √%.2f = %.2f%n", num1, resultado);
                } else {
                    System.out.println("Error: Raiz cuadrada de numero negativo no es permitida.");
                }
                break;
            case 7:
                if (num1 > 0) {
                    resultado = Math.log(num1);
                    System.out.printf("Resultado: log(%.2f) = %.2f%n", num1, resultado);
                } else {
                    System.out.println("Error: Logaritmo de numero no positivo no es permitida.");
                }
                break;  
            case 8:
                resultado = Math.sin(Math.toRadians(num1));
                System.out.printf("Resultado: sin(%.2f) = %.2f%n", num1, resultado);
                break;
            case 9:
                resultado = Math.cos(Math.toRadians(num1)); 
                System.out.printf("Resultado: cos(%.2f) = %.2f%n", num1, resultado);
                break;
            case 10:
                resultado = Math.tan(Math.toRadians(num1));
                System.out.printf("Resultado: tan(%.2f) = %.2f%n", num1, resultado);
                break;
            default:
                System.out.println("Opcion invalida.");
                break;
            }
        }
    
}
