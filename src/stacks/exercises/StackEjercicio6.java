package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class StackEjercicio6 {

    public void run() {
        System.out.println("\n----Ejercicio 3.06: Copia independiente de una pila-----");

        probar(new int[]{1, 2, 3}, "Original y copia [1, 2, 3]");
        probar(new int[]{}, "Dos pilas vacías independientes");
        probar(new int[]{5, 5}, "Ambas conservan los dos valores");
    }

    public Deque<Integer> copiarPila(Deque<Integer> original) {
        Deque<Integer> copia = new ArrayDeque<>();
        if (original == null) {
            return copia;
        }

        Deque<Integer> auxiliar = new ArrayDeque<>();

        while (!original.isEmpty()) {
            auxiliar.push(original.pop());
        }

        while (!auxiliar.isEmpty()) {
            int elemento = auxiliar.pop();
            original.push(elemento);
            copia.push(elemento);
        }

        return copia;
    }

    private void probar(int[] iniciales, String etiqueta) {
        Deque<Integer> original = new ArrayDeque<>();
        for (int v : iniciales) {
            original.push(v);
        }

        Deque<Integer> copia = copiarPila(original);
        List<Integer> listaOrig = new ArrayList<>(original);
        List<Integer> listaCopia = new ArrayList<>(copia);

        System.out.println(etiqueta + " -> Original: " + listaOrig + " | Copia: " + listaCopia);
    }
}