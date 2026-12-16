package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class StackEjercicio3 {

    public void run() {
        System.out.println("\n=== Ejercicio 3.03: Extraccion de los ultimos k elementos ===");

        // Casos de la tabla (el ultimo elemento es el tope de la pila)
        probar(new int[]{1, 2, 3}, 2);
        probar(new int[]{1}, 5);
        probar(new int[]{1}, 0);
    }

    // Logica: saca hasta k elementos desde el tope de la pila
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

    // Presentacion: arma la pila, ejecuta y muestra la salida
    private void probar(int[] iniciales, int k) {
        Deque<Integer> pila = new ArrayDeque<>();
        for (int valor : iniciales) {
            pila.push(valor);
        }

        try {
            int[] extraidos = extraerUltimosK(pila, k);
            List<Integer> restantes = new ArrayList<>(pila);

            System.out.println("Inicial: " + Arrays.toString(iniciales)
                    + ", k = " + k
                    + " -> Extraidos: " + Arrays.toString(extraidos)
                    + " | Quedan en pila: " + restantes);
        } catch (IllegalArgumentException e) {
            System.out.println("Inicial: " + Arrays.toString(iniciales)
                    + ", k = " + k
                    + " -> Error controlado: " + e.getMessage());
        }
    }
}