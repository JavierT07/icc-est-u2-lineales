package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio7 {
    public void run() {
        System.out.println("\n----- Ejercicio 3.07: Eliminacion de un valor ----");

        // Casos de la tabla
        probarEliminacion(new int[]{2, 4, 2, 7}, 2);
        probarEliminacion(new int[]{1, 3}, 8);
        probarEliminacion(new int[]{5, 5}, 5);

        // Caso adicional: pila vacia o multiples ocurrencias
        probarEliminacion(new int[]{10, 20, 10, 30, 10}, 10);
    }

    // Presentacion: arma la pila, llama a eliminarValor y muestra el resultado
    private void probarEliminacion(int[] iniciales, int objetivo) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int v : iniciales) {
            stack.push(v);
        }

        try {
            int cantidadEliminada = eliminarValor(stack, objetivo);
            System.out.println("Entrada: " + pilaComoTexto(stack)
                    + ", objetivo = " + objetivo
                    + " -> Estado final: " + pilaComoTexto(stack)
                    + "; cantidad: " + cantidadEliminada);
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }

    // Logica: elimina todas las apariciones de objetivo conservando el orden relativo
    public int eliminarValor(Deque<Integer> pila, int objetivo) {
        if (pila == null) {
            throw new IllegalArgumentException("La pila no puede ser nula");
        }

        Deque<Integer> auxiliar = new ArrayDeque<>();
        int eliminados = 0;

        // 1. Transferir solo los valores distintos al objetivo
        while (!pila.isEmpty()) {
            int actual = pila.pop();
            if (actual == objetivo) {
                eliminados++;
            } else {
                auxiliar.push(actual);
            }
        }

        // 2. Restaurar el orden original devolviendo los elementos desde auxiliar
        while (!auxiliar.isEmpty()) {
            pila.push(auxiliar.pop());
        }

        return eliminados;
    }

    // Convierte la pila a texto usando unicamente operaciones de pila
    private String pilaComoTexto(Deque<Integer> pila) {
        if (pila.isEmpty()) {
            return "[]";
        }
        Deque<Integer> temp = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder("[");
        boolean primero = true;

        while (!pila.isEmpty()) {
            temp.push(pila.pop());
        }
        while (!temp.isEmpty()) {
            int val = temp.pop();
            pila.push(val);
            if (!primero) {
                sb.append(", ");
            }
            sb.append(val);
            primero = false;
        }
        sb.append("]");
        return sb.toString();
    }
    
}
