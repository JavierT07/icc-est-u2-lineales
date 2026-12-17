package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class StackEjercicio7 {

    public void run() {
        System.out.println("\n--- Ejercicio 3.07: Eliminacion de un valor -----");

        probar(new int[]{2, 4, 2, 7}, 2);
        probar(new int[]{1, 3}, 8);
        probar(new int[]{5, 5}, 5);
    }

    public int eliminarValor(Deque<Integer> pila, int objetivo) {
        if (pila == null || pila.isEmpty()) {
            return 0;
        }

        Deque<Integer> auxiliar = new ArrayDeque<>();
        int eliminados = 0;

        while (!pila.isEmpty()) {
            int actual = pila.pop();
            if (actual == objetivo) {
                eliminados++;
            } else {
                auxiliar.push(actual);
            }
        }

        while (!auxiliar.isEmpty()) {
            pila.push(auxiliar.pop());
        }

        return eliminados;
    }

    private void probar(int[] iniciales, int objetivo) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int v : iniciales) {
            stack.push(v);
        }

        int cantidad = eliminarValor(stack, objetivo);
        List<Integer> estadoFinal = new ArrayList<>(stack);

        System.out.println(estadoFinal + "; " + cantidad);
    }
}