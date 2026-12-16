package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StackEjercicio3 {
    public void run() {
        System.out.println("\n=== Ejercicio 3.03: Extraccion de los ultimos k elementos ===");

        // Casos de la tabla (el ultimo elemento de la lista es el tope de la pila)
        probarCaso(new int[]{1, 2, 3}, 2);
        probarCaso(new int[]{1}, 5);
        probarCaso(new int[]{1}, 0);

        // Caso adicional (requisito de la practica)
        probarCaso(new int[]{10, 20, 30, 40}, 2);
    }

    // Presentacion: arma la pila, llama a la logica y muestra resultados
    private void probarCaso(int[] elementosIniciales, int k) {
        Deque<Integer> stack = crearPilaDesdeArreglo(elementosIniciales);
        try {
            int[] extraidos = extraerUltimosK(stack, k);
            System.out.println("Inicial: " + Arrays.toString(elementosIniciales) + ", k = " + k
                    + " -> Retorno: " + Arrays.toString(extraidos)
                    + "; estado final: " + pilaEnArreglo(stack));
        } catch (IllegalArgumentException e) {
            System.out.println("Inicial: " + Arrays.toString(elementosIniciales) + ", k = " + k
                    + " -> Error controlado: " + e.getMessage());
        }
    }

    // Logica: retira hasta k elementos de la pila y los devuelve en orden de extraccion
    public int[] extraerUltimosK(Deque<Integer> pila, int k) {
        if (pila == null) {
            throw new IllegalArgumentException("La pila no puede ser nula");
        }
        if (k < 0) {
            throw new IllegalArgumentException("k no puede ser negativo");
        }
        if (k == 0 || pila.isEmpty()) {
            return new int[0];
        }

        int cantidad = Math.min(k, pila.size());
        int[] extraidos = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            extraidos[i] = pila.pop();
        }

        return extraidos;
    }

    private Deque<Integer> crearPilaDesdeArreglo(int[] valores) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int v : valores) {
            stack.push(v);
        }
        return stack;
    }

    // Convierte la pila de base a tope para mostrarla facil en consola
    private String pilaEnArreglo(Deque<Integer> pila) {
        int[] arr = new int[pila.size()];
        int id= arr.length - 1;
        for (int valor : pila) {
            arr[id--] = valor;
        }
        return Arrays.toString(arr);
    }
}
    

