package queue;

import java.util.Scanner;

public class TesteQueue {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Informe o valor que deseja adicionar a fila: ");
//        int value = sc.nextInt();

        Queue Fila = new Queue();
        System.out.println(Fila.Enqueue(10));
        System.out.println(Fila.Enqueue(20));
        System.out.println(Fila.Enqueue(30));
        System.out.println(Fila.Enqueue(40));
        System.out.println(Fila.Enqueue(50));
//        System.out.println(Fila.getHead());
//        System.out.println(Fila.getTail());
        System.out.println(Fila.Dequeue());
        System.out.println(Fila.getHead());
        System.out.println(Fila.getTail());
//        System.out.println(Fila.getTail());
//        System.out.println(Fila.isEmpty());


    }
}
