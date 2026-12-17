package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio5 {

    public void run() {
        System.out.println("\n----- Ejercicio 3.05: Conversion decimal a binario -----");

        probar(13);
        probar(8);
        probar(0);
    }

    public String decimalABinario(int numero) {
        if (numero <= 0) {
            return "0";
        }

        Deque<Integer> stack = new ArrayDeque<>();
        int actual = numero;

        while (actual > 0) {
            stack.push(actual % 2);
            actual = actual / 2;
        }

        StringBuilder binario = new StringBuilder();
        while (!stack.isEmpty()) {
            binario.append(stack.pop());
        }

        return binario.toString();
    }

    private void probar(int numero) {
        System.out.println("Entrada: " + numero + " -> Salida: " + decimalABinario(numero));
    }
}