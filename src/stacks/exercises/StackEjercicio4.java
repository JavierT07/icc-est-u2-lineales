package stacks.exercises;

import java.util.Arrays;

public class StackEjercicio4 {

    private final int[] datos;
    private int tope;

    public StackEjercicio4() {
        this(1);
    }

    public StackEjercicio4(int capacidad) {
        int cap = capacidad > 0 ? capacidad : 1;
        this.datos = new int[cap];
        this.tope = 0;
    }

    public void run() {
        System.out.println("\n=== Ejercicio 3.04: Pila de capacidad fija ===");

        // 1.- capacidad 2; push 4, push 5, push 6 -> Rechazar 6; [4, 5]
        StackEjercicio4 p1 = new StackEjercicio4(2);
        String msg1 = "";
        if (!p1.push(4)) {
            msg1 = "Rechazar 4; ";
        }
        if (!p1.push(5)) {
            msg1 = "Rechazar 5; ";
        }
        if (!p1.push(6)) {
            msg1 = "Rechazar 6; ";
        }
        System.out.println(msg1 + p1.estadoArreglo());

        // Escenario 2: capacidad 1; push 8, pop, push 9 -> Retorno 8; [9]
        StackEjercicio4 p2 = new StackEjercicio4(1);
        p2.push(8);
        Integer sacado = p2.pop();
        p2.push(9);
        System.out.println("Retorno " + sacado + "; " + p2.estadoArreglo());
    }

    public boolean push(int valor) {
        if (tope == datos.length) {
            return false;
        }
        datos[tope] = valor;
        tope++;
        return true;
    }

    public Integer pop() {
        if (isEmpty()) {
            return null;
        }
        tope--;
        return datos[tope];
    }

    public Integer peek() {
        if (isEmpty()) {
            return null;
        }
        return datos[tope - 1];
    }

    public int size() {
        return tope;
    }

    public boolean isEmpty() {
        return tope == 0;
    }

    public String estadoArreglo() {
        return Arrays.toString(Arrays.copyOf(datos, tope));
    }
}