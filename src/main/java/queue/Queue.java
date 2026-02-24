package queue;

import java.util.ArrayList;

public class Queue {
    private int head;
    private int tail;
    private ArrayList<Integer> queue;

    public Queue() {
        this.head = 0;
        this.tail = 0;
        this.queue = new ArrayList<>();
    }

    public int getHead() {
        return head;
    }

    public void setHead(int head) {
        this.head = head;
    }

    public int getTail() {
        return tail;
    }

    public void setTail(int tail) {
        this.tail = tail;
    }

    public ArrayList<Integer> getQueue() {
        return queue;
    }

    public void setQueue(ArrayList<Integer> queue) {
        this.queue = queue;
    }

    public ArrayList<Integer> Enqueue(int value) {
        if (value <= 0) {
            return null;
        }
        if(queue.size() == 0) {
            this.head = value;
            this.tail = value;
            queue.add(value);
            return queue;
        }

        this.tail = value;
        queue.add(value);

        return queue;
    }

    public ArrayList<Integer> Dequeue() {
        //1 - Verificar se o array está vazio
        if(queue.size() == 0){
            return null;
        }

        queue.remove(0);
        if (!queue.isEmpty()) {
            this.head = queue.get(0);
        } else {
            this.head = 0;
            this.tail = 0;
        }
        return queue;
    }

    public int peek() {
        return this.head;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }









}
