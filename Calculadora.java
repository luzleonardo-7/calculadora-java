import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        // Objeto Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);
        
        double num1, num2, resultado;
        char operador;

        System.out.println("--- Calculadora Java ---");

        // Entrada do primeiro número
        System.out.print("Digite o primeiro número: ");
        num1 = scanner.nextDouble();

        // Entrada do operador
        System.out.print("Digite a operação (+, -, *, /): ");
        operador = scanner.next().charAt(0);

        // Entrada do segundo número
        System.out.print("Digite o segundo número: ");
        num2 = scanner.nextDouble();

        // Lógica da calculadora
        switch (operador) {
            case '+':
                resultado = num1 + num2;
                break;
            case '-':
                resultado = num1 - num2;
                break;
            case '*':
                resultado = num1 * num2;
                break;
            case '/':
                // Verificação de divisão por zero
                if (num2 != 0) {
                    resultado = num1 / num2;
                } else {
                    System.out.println("Erro: Divisão por zero!");
                    return;
                }
                break;
            default:
                System.out.println("Operador inválido!");
                return;
        }

        // Exibição do resultado
        System.out.println("O resultado é: " + resultado);
        
        scanner.close();
    }
}
