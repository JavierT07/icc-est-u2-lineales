package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {

    public void run() {
        System.out.println("\n---- Ejercicio 3.02: Inversion de caracteres ------");

        probar("Java");
        probar("a b");
        probar("");
    }

    public String reverse(String text) {
        if (text == null) {
            return "cadena vacía";
        }
        if (text.isEmpty()) {
            return "cadena vacía";
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c <= 127) {
                stack.push(c);
            }
        }

        StringBuilder invertida = new StringBuilder();
        while (!stack.isEmpty()) {
            invertida.append(stack.pop());
        }

        return invertida.toString();
    }

    private void probar(String texto) {
        String resultado = reverse(texto);
        if (texto == null || texto.isEmpty()) {
            System.out.println("Entrada: cadena vacía -> Salida: " + resultado);
        } else {
            System.out.println("Entrada: " + texto + " -> Salida: " + resultado);
        }
    }
}