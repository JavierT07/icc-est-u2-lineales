package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class StackEjercicio1 {

    public void run() {
        System.out.println("\n--- Ejercicio 3.01: Registro de numeros ---");

        // Caso 1 de la tabla: push 4, push 7, peek, pop, size -> 7, 7, 1
        List<String> caso1 = new ArrayList<>();
        caso1.add("push 4");
        caso1.add("push 7");
        caso1.add("peek");
        caso1.add("pop");
        caso1.add("size");
        procesar(caso1);

        // Caso 2 de la tabla: pop, peek sobre pila vacia -> Pila vacía, Pila vacía
        List<String> caso2 = new ArrayList<>();
        caso2.add("pop");
        caso2.add("peek");
        procesar(caso2);
    }

    public void procesar(List<String> comandos) {
        Deque<Integer> pila = new ArrayDeque<>();
        List<String> salida = new ArrayList<>();

        for (String comando : comandos) {
            String cmd = comando.trim().toLowerCase();

            if (cmd.startsWith("push ")) {
                int numero = Integer.parseInt(cmd.substring(5).trim());
                pila.push(numero); // Mete el numero arriba
            } else if (cmd.equals("peek")) {
                if (pila.isEmpty()) {
                    salida.add("Pila vacía");
                } else {
                    salida.add(String.valueOf(pila.peek())); // Solo mira el tope
                }
            } else if (cmd.equals("pop")) {
                if (pila.isEmpty()) {
                    salida.add("Pila vacía");
                } else {
                    salida.add(String.valueOf(pila.pop())); // Saca y quita el tope
                }
            } else if (cmd.equals("size")) {
                salida.add(String.valueOf(pila.size())); // Cantidad actual
            }
        }

        System.out.println("Salida: " + String.join(", ", salida));
        System.out.println("Tamano final: " + pila.size());
    }
}