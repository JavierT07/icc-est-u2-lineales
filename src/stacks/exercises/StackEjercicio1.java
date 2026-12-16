package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class StackEjercicio1 {


    public void run() {
        System.out.println("\n=== Ejercicio 3.01: Registro de numeros ===");
    }

    public static class ResultadoRegistro {
        private final List<String> salidas;
        private final int tamanoFinal;

        public ResultadoRegistro(List<String> salidas, int tamanoFinal) {
            this.salidas = salidas;
            this.tamanoFinal = tamanoFinal;
        }

        public List<String> getSalidas() {
            return salidas;
        }

        public int getTamanoFinal() {
            return tamanoFinal;
        }
    }

    public ResultadoRegistro ejecutarOperaciones(List<String> operaciones) {
        Deque<Integer> pila = new ArrayDeque<>();
        List<String> salidas = new ArrayList<>();

        for (String op : operaciones) {
            String cmd = op.trim();

            if (cmd.startsWith("push ")) {
                int valor = Integer.parseInt(cmd.substring(5).trim());
                pila.push(valor);
            } else if (cmd.equals("peek")) {
                salidas.add(pila.isEmpty() ? "Pila vacía" : String.valueOf(pila.peek()));
            } else if (cmd.equals("pop")) {
                salidas.add(pila.isEmpty() ? "Pila vacía" : String.valueOf(pila.pop()));
            } else if (cmd.equals("size")) {
                salidas.add(String.valueOf(pila.size()));
            }
        }

        return new ResultadoRegistro(salidas, pila.size());
    }
}