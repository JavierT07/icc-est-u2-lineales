package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio6 {
    public void run() {
        System.out.println("\n=== Ejercicio 3.06: Copia independiente de una pila ===");

        // Casos de la tabla
        probarCopia(new int[]{1, 2, 3});
        probarCopia(new int[]{});
        probarCopia(new int[]{5, 5});

        // Caso adicional: verificar independencia modificando la copia
        probarIndependencia();
    }

    // Presentacion: arma la pila original, llama a copiarPila y muestra el resultado
    private void probarCopia(int[] valores) {
        Deque<Integer> original = new ArrayDeque<>();
        for (int v : valores) {
            original.push(v);
        }

        try {
            Deque<Integer> copia = copiarPila(original);
            System.out.println("Entrada: " + pilaComoTexto(original)
                    + " -> Original: " + pilaComoTexto(original)
                    + " | Copia: " + pilaComoTexto(copia));
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }

    private void probarIndependencia() {
        Deque<Integer> original = new ArrayDeque<>();
        original.push(10);
        original.push(20);

        Deque<Integer> copia = copiarPila(original);
        copia.pop();
        copia.push(99);

        System.out.println("Caso extra (modificando copia) -> Original: "
                + pilaComoTexto(original) + " | Copia: " + pilaComoTexto(copia));
    }

    // Logica: copia una pila usando solo operaciones de pila y una pila auxiliar
    public Deque<Integer> copiarPila(Deque<Integer> original) {
        if (original == null) {
            throw new IllegalArgumentException("La pila original no puede ser nula");
        }

        Deque<Integer> auxiliar = new ArrayDeque<>();
        Deque<Integer> copia = new ArrayDeque<>();

        // 1. Vaciar original hacia auxiliar (queda invertida)
        while (!original.isEmpty()) {
            auxiliar.push(original.pop());
        }

        // 2. Restaurar original y llenar copia en el orden LIFO original
        while (!auxiliar.isEmpty()) {
            int elemento = auxiliar.pop();
            original.push(elemento);
            copia.push(elemento);
        }

        return copia;
    }

    // Convierte la pila a texto sacando y restaurando solo con operaciones de pila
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
