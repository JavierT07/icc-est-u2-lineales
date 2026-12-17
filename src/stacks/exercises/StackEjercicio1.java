package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class StackEjercicio1 {

    public void run() {
        System.out.println("\n----- Ejercicio 3.01: Registro de numeros----");

        List<String> caso1 = new ArrayList<>();
        caso1.add("push 4");
        caso1.add("push 7");
        caso1.add("peek");
        caso1.add("pop");
        caso1.add("size");
        procesar(caso1);

        List<String> caso2 = new ArrayList<>();
        caso2.add("pop");
        caso2.add("peek");
        procesar(caso2);
    }

    public void procesar(List<String> comandos) {
        Deque<Integer> stack = new ArrayDeque<>();
        List<String> salida = new ArrayList<>();

        for (String comando : comandos) {
            String cmd = comando.trim().toLowerCase();

            if (cmd.startsWith("push ")) {
                int numero = Integer.parseInt(cmd.substring(5).trim());
                stack.push(numero);
            } else if (cmd.equals("peek")) {
                if (stack.isEmpty()) {
                    salida.add("Pila vacía");
                } else {
                    salida.add(String.valueOf(stack.peek()));
                }
            } else if (cmd.equals("pop")) {
                if (stack.isEmpty()) {
                    salida.add("Pila vacía");
                } else {
                    salida.add(String.valueOf(stack.pop()));
                }
            } else if (cmd.equals("size")) {
                salida.add(String.valueOf(stack.size()));
            }
        }

        System.out.println("Salida: " + String.join(", ", salida));
        System.out.println("Tamano final: " + stack.size());
    }
}