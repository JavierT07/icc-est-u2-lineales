package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {

    public void run() {
        System.out.println("\n=== Ejercicio 3.02: Inversion de caracteres ===");

        probar("Java");        // Salida esperada: avaJ
        probar("a b");         // Salida esperada: b a
        probar("");            // Salida esperada: cadena vacía
    }

    // Logica: invierte una cadena ASCII usando una pila de caracteres
    public String reverse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("El texto no puede ser nulo");
        }

        if (text.isEmpty()) {
            return "cadena vacía";
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c > 127) {
                throw new IllegalArgumentException("Caracter fuera de ASCII: '" + c + "'");
            }
            stack.push(c);
        }

        StringBuilder invertida = new StringBuilder();
        while (!stack.isEmpty()) {
            invertida.append(stack.pop());
        }

        return invertida.toString();
    }

    // Presentacion: muestra la entrada y la salida en consola
    private void probar(String texto) {
        try {
            String resultado = reverse(texto);
            String entradaMostrada = texto.isEmpty() ? "cadena vacía" : texto;
            System.out.println("Entrada: " + entradaMostrada + " -> Salida: " + resultado);
        } catch (IllegalArgumentException e) {
            System.out.println("Entrada: " + texto + " -> Error controlado: " + e.getMessage());
        }
    }
} 

