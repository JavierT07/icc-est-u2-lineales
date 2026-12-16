package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {
    public void run() {
        System.out.println("\n=== Ejercicio 3.02: Inversion de caracteres ===");

        // Casos de la tabla
        ejecutarPrueba("Java");
        ejecutarPrueba("a b");
        ejecutarPrueba("");

        // Casos adicionales (requisito de la práctica)
        ejecutarPrueba("Estructura de Datos");
        ejecutarPrueba("Cañon");
    }

    // Presentación: imprime el resultado o el error controlado en consola
    private void ejecutarPrueba(String texto) {
        try {
            String resultado = reverse(texto);
            System.out.println("Entrada: \"" + texto + "\" -> Salida: \"" + resultado + "\"");
        } catch (IllegalArgumentException e) {
            System.out.println("Entrada: \"" + texto + "\" -> Error controlado: " + e.getMessage());
        }
    }

    // Lógica: invierte una cadena no nula de caracteres ASCII usando una pila
    public String reverse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("El texto no puede ser nulo");
        }

        Deque<Character> pila = new ArrayDeque<>();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c > 127) {
                throw new IllegalArgumentException("Caracter fuera de ASCII: '" + c + "'");
            }
            pila.push(c);
        }

        StringBuilder invertida = new StringBuilder(text.length());
        while (!pila.isEmpty()) {
            invertida.append(pila.pop());
        }

        return invertida.toString();
    }
}
    

