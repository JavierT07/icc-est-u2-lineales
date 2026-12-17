package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class StackEjercicio3 {

    public void run() {
        System.out.println("\n--- Ejercicio 3.03: Extraccion de los ultimos k elementos ------");

        probar(new int[]{1, 2, 3}, 2);
        probar(new int[]{1}, 5);
        probar(new int[]{1}, 0);
    }

    public int[] extraerUltimosK(Deque<Integer> pila, int k) {
        if (pila == null || k <= 0 || pila.isEmpty()) {
            return new int[0];
        }

        int cantidad = Math.min(k, pila.size());
        int[] extraidos = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            extraidos[i] = pila.pop();
        }

        return extraidos;
    }

    private void probar(int[] iniciales, int k) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int valor : iniciales) {
            stack.push(valor);
        }

        int[] extraidos = extraerUltimosK(stack, k);
        List<Integer> restantes = new ArrayList<>(stack);

        System.out.println("Retorno: " + Arrays.toString(extraidos)
                + "; estado final: " + restantes);
    }
}