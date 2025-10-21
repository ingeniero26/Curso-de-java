package practicas.variados;
// programa de calculadora basica con interfaz grafica (suma, resta, multiplicacion, division)
import javax.swing.*;

public class CalculadoraBasicaInterfaz {
    public static void main(String[] args) {
        String num1Str = JOptionPane.showInputDialog("Ingrese el primer numero:");
        String num2Str = JOptionPane.showInputDialog("Ingrese el segundo numero:");

        double num1 = Double.parseDouble(num1Str);
        double num2 = Double.parseDouble(num2Str);

        String[] opciones = {"Suma (+)", "Resta (-)", "Multiplicacion (*)", "Division (/)"};
        int opcion = JOptionPane.showOptionDialog(null, "Seleccione la operacion:", "Calculadora Basica",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, opciones, opciones[0]);

        double resultado = 0;
        String mensajeResultado = "";

        switch (opcion) {
            case 0:
                resultado = num1 + num2;
                mensajeResultado = String.format("Resultado: %.2f + %.2f = %.2f", num1, num2, resultado);
                break;
            case 1:
                resultado = num1 - num2;
                mensajeResultado = String.format("Resultado: %.2f - %.2f = %.2f", num1, num2, resultado);
                break;
            case 2:
                resultado = num1 * num2;
                mensajeResultado = String.format("Resultado: %.2f * %.2f = %.2f", num1, num2, resultado);
                break;
            case 3:
                if (num2 != 0) {
                    resultado = num1 / num2;
                    mensajeResultado = String.format("Resultado: %.2f / %.2f = %.2f", num1, num2, resultado);
                } else {
                    mensajeResultado = "Error: Division por cero no es permitida.";
                }
                break;
            default:
                mensajeResultado = "Opcion invalida.";
                break;
        }

        JOptionPane.showMessageDialog(null, mensajeResultado);
    }
    
}
