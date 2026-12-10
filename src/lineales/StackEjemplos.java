package lineales;

import java.util.Stack;

import models.Person;


public class StackEjemplos {

    public StackEjemplos(){
       // runEjemplo1();
        //runEjemplo2();
        runEjemplo3();


    }
    /**
     * 
     */
   /*  private void runEjemplo1(){
        System.out.println( "E1 -- Stack con arreglo");

        int[] stack = new int[5];

        int size = 0;
        stack[size++] = 10; //repasar
        stack[size++] = 20;
        stack[size++] = 30;
        //Peek
        System.out.println("Top :" + stack[size - 1]);

        //Pop
        int value = stack[--size];

        System.out.println("Saque --> " + value);
        System.out.println("New Top --> " + stack[size - 1]);
        System.out.println("Tamanio --> " + size);
        System.out.println("Tamanio --> " + stack.length);
         
    }
    */

    /*private void runEjemplo2(){
        System.out.println("E2 -> Stack");

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamanio \t" + stack.size());
        System.out.println("Tope\t" + stack.peek());
        System.out.println("Tope\t" + stack.size());
        System.out.println("Tope\t" + stack.pop());
        System.out.println("Tope\t" + stack.size());
        System.out.println("Pila\t" + stack);

    }
    //como bajo complejidad?
    // creo una variable y retorno una variable
    */
   private void runEjemplo3(){

        System.out.println("\nE3 -> Stack");

        Stack<Person> stack = new Stack<>();

        stack.push(new Person(1, "Juan", 20));
        stack.push(new Person(2, "Maria", 22));
        stack.push(new Person(3, "Ana", 25));
        stack.push(new Person(4, "Pedro", 27));
        stack.push(new Person(5, "Juan", 24));
       
        System.out.println("Pila \t" + stack);
        Person p = stack.pop();
        stack.pop();

        System.out.println(stack.pop());
        Person p2 = stack.peek();
        stack.push(p);
        System.out.println("Tamanio\t" + stack.size());
        

    }
}
