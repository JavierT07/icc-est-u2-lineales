package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio5 {
    public void run() {
        System.out.println("\n=== Ejercicio 3.05: Conversion decimal a binario ===");

        // Casos de la tabla
        probarConversion(13);
        probarConversion(8);
        probarConversion(0);

        // Casos adicionales (requisito de la practica)
        probarConversion(25);
        probarConversion(-3);
    }

    // Presentacion: llama a la logica y muestra el resultado o error controlado
    private void probarConversion(int numero) {
        try {
            String binario = decimalABinario(numero);
            System.out.println("Entrada: " + numero + " -> Binario: " + binario);
        } catch (IllegalArgumentException e) {
            System.out.println("Entrada: " + numero + " -> Error controlado: " + e.getMessage());
        }
    }

    // Logica: convierte un entero no negativo a binario usando una pila
    public String decimalABinario(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("El numero no puede ser negativo");
        }
        if (numero == 0) {
            return "0";
        }

        Deque<Integer> stack = new ArrayDeque<>();
        int actual = numero;

        while (actual > 0) {
            int residuo = actual % 2;
            stack.push(residuo);
            actual = actual / 2;
        }

        StringBuilder binario = new StringBuilder();
        while (!stack.isEmpty()) {
            binario.append(stack.pop());
        }

        return binario.toString();
    }
}
    

