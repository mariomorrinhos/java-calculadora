// Calculadora.java
package ifgoiano.calculadora;

import java.util.Stack;
import java.util.Scanner;

/**

 * @author Mario Henrique
 */
public class Calculadora {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("### Calculadora Simples ###");
        System.out.println("Instrução: Digite uma expressão matemática com espaços entre cada elemento.");
        System.out.print("Exemplo: ( 10 + 5 ) * 2\n> ");

        String infixa = scanner.nextLine();

        try {
            // 1. Converte a expressão infixa para pós-fixa (mais fácil para o computador calcular)
            String posfixa = infixaParaPosfixa(infixa);
            
            // 2. Calcula o resultado da expressão pós-fixa
            double resultado = avaliarPosfixa(posfixa);

            // 3. Mostra o resultado
            System.out.println("Resultado: " + resultado);

        } catch (Exception e) {
            System.err.println("Erro! Verifique se a expressão está correta e com espaços.");
        }
        
        scanner.close();
    }

    /**
     * Converte uma expressão infixa para pós-fixa.
     */
    private static String infixaParaPosfixa(String infixa) {
        StringBuilder posfixa = new StringBuilder();
        Stack<String> pilha = new Stack<>();
        
        // Separa a expressão em "tokens" (números, operadores, etc.)
        String[] tokens = infixa.split("\\s+");

        for (String token : tokens) {
            // Se for um número, adiciona diretamente à saída
            if (isNumeric(token)) {
                posfixa.append(token).append(" ");
            } 
            // Se for um parêntese de abertura, empilha
            else if (token.equals("(")) {
                pilha.push(token);
            } 
            // Se for um parêntese de fechamento, desempilha até encontrar o de abertura
            else if (token.equals(")")) {
                while (!pilha.peek().equals("(")) {
                    posfixa.append(pilha.pop()).append(" ");
                }
                pilha.pop(); // Remove o "(" da pilha
            } 
            // Se for um operador...
            else {
                while (!pilha.isEmpty() && getPrecedencia(token) <= getPrecedencia(pilha.peek())) {
                    posfixa.append(pilha.pop()).append(" ");
                }
                pilha.push(token);
            }
        }

        // Desempilha os operadores restantes
        while (!pilha.isEmpty()) {
            posfixa.append(pilha.pop()).append(" ");
        }

        return posfixa.toString().trim();
    }

    /**
     * Calcula o resultado de uma expressão pós-fixa.
     */
    private static double avaliarPosfixa(String posfixa) {
        Stack<Double> pilha = new Stack<>();
        String[] tokens = posfixa.split("\\s+");

        for (String token : tokens) {
            // Se for um número, empilha
            if (isNumeric(token)) {
                pilha.push(Double.parseDouble(token));
            } 
            // Se for um operador, desempilha dois números, calcula e empilha o resultado
            else {
                double num2 = pilha.pop();
                double num1 = pilha.pop();

                switch (token) {
                    case "+": pilha.push(num1 + num2); break;
                    case "-": pilha.push(num1 - num2); break;
                    case "*": pilha.push(num1 * num2); break;
                    case "/": pilha.push(num1 / num2); break;
                }
            }
        }
        // O resultado final é o único valor restante na pilha
        return pilha.pop();
    }

    // --- Métodos Auxiliares ---

    // Retorna a precedência de um operador
    private static int getPrecedencia(String op) {
        if (op.equals("+") || op.equals("-")) {
            return 1;
        }
        if (op.equals("*") || op.equals("/")) {
            return 2;
        }
        return 0; // Para parênteses
    }

    // Verifica se o texto é um número
    private static boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}