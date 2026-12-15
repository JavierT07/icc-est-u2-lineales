package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StacksDemos3 {
    static int evaluate(String expression) {
        if (expression.isBlank()) {
            throw new IllegalArgumentException("Expresión vacía");
        }
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : expression.strip().split("\\s+")) {
            if (!token.equals("+") && !token.equals("-")
                    && !token.equals("*") && !token.equals("/")) {
                stack.push(Integer.parseInt(token));
                continue;
            }
            if (stack.size() < 2) {
                throw new IllegalArgumentException("Operandos insuficientes");
            }
            int right = stack.pop();
            int left = stack.pop();
            int result;
            switch (token) {
                case "+":
                    result = left + right;
                    break;
                case "-":
                    result = left - right;
                    break;
                case "*":
                    result = left * right;
                    break;
                default:
                    if (right == 0) {
                        throw new IllegalArgumentException("División por cero");
                    }
                    result = left / right;
            }
            stack.push(result);
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Operandos sobrantes");
        }
        return stack.pop();
    }

    public void run() {
        System.out.println("=== Demo 3: Evaluación de expresiones posfijas ===");
        
        // Caso válido del material teórico
        try {
            System.out.println("8 3 - 2 * -> " + evaluate("8 3 - 2 *"));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Pruebas de excepciones esperadas (cada una en su try-catch para no cortar las demás)
        String[] invalidCases = { "", "5 +", "5 0 /", "5 3 2 +", "5 a +" };
        for (String expr : invalidCases) {
            try {
                System.out.println(expr + " -> " + evaluate(expr));
            } catch (Exception e) {
                System.out.println("Excepción controlada para '" + expr + "': " + e.getMessage());
            }
        }
    }
    
}
