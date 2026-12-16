package stacks.exercises;

import java.util.Arrays;

public class StackEjercicio4 {
    public void run() {
        System.out.println("\n=== Ejercicio 3.04: Pila de capacidad fija ===");

        // Escenario 1 : capacidad 2; push 4, push 5, push 6 -> Rechazar 6; [4, 5]
        ejecutarEscenario1();

        // Escenario 2 : capacidad 1; push 8, pop, push 9 -> Retorno 8; [9]
        ejecutarEscenario2();

        // Escenario adicional: probar peek y pop en pila vacia + rechazo al llenar
        ejecutarEscenarioExtra();
    }

    private void ejecutarEscenario1() {
        PilaFija stack = new PilaFija(2);
        String evento = "";
        stack.push(4);
        stack.push(5);
        try {
            stack.push(6);
        } catch (IllegalStateException e) {
            evento = "Rechazar 6";
        }
        System.out.println("Escenario (cap 2; push 4, push 5, push 6) -> "
                + evento + "; " + Arrays.toString(stack.toArray()));
    }

    private void ejecutarEscenario2() {
        PilaFija stack = new PilaFija(1);
        stack.push(8);
        int sacado = stack.pop();
        stack.push(9);
        System.out.println("Escenario (cap 1; push 8, pop, push 9) -> Retorno "
                + sacado + "; " + Arrays.toString(stack.toArray()));
    }

    private void ejecutarEscenarioExtra() {
        PilaFija stack = new PilaFija(2);
        String msgVacia = "";
        try {
            stack.pop();
        } catch (IllegalStateException e) {
            msgVacia = "Error pop vacia: " + e.getMessage();
        }
        stack.push(10);
        stack.push(20);
        System.out.println("Escenario extra (size=" + stack.size()
                + ", isEmpty=" + stack.isEmpty()
                + ", peek=" + stack.peek()
                + ", estado=" + Arrays.toString(stack.toArray())
                + ") | " + msgVacia);
    }

    // Logica: pila de enteros con arreglo y capacidad fija positiva
    public static class PilaFija {
        private final int[] datos;
        private int tope; // cantidad de elementos actuales (0 = vacia)

        public PilaFija(int capacidad) {
            if (capacidad <= 0) {
                throw new IllegalArgumentException("La capacidad debe ser positiva");
            }
            this.datos = new int[capacidad];
            this.tope = 0;
        }

        public void push(int valor) {
            if (tope == datos.length) {
                throw new IllegalStateException("Pila llena");
            }
            datos[tope] = valor;
            tope++;
        }

        public int pop() {
            if (isEmpty()) {
                throw new IllegalStateException("Pila vacia");
            }
            tope--;
            return datos[tope];
        }

        public int peek() {
            if (isEmpty()) {
                throw new IllegalStateException("Pila vacia");
            }
            return datos[tope - 1];
        }

        public int size() {
            return tope;
        }

        public boolean isEmpty() {
            return tope == 0;
        }

        public int[] toArray() {
            return Arrays.copyOf(datos, tope);
        }
    }
    
}
