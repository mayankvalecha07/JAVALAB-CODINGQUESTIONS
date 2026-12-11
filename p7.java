package JavaLabPlan;

import java.util.LinkedList;
import java.util.Queue;

class Buffer {
    private Queue<Integer> items = new LinkedList<>();
    private final int capacity = 3;

    public synchronized void produce(int value) throws InterruptedException {
        while (items.size() == capacity) {
            wait();
        }

        items.add(value);
        System.out.println("Produced: " + value + " | Buffer: " + items);
        notifyAll();
    }

    public synchronized int consume() throws InterruptedException {
        while (items.isEmpty()) {
            wait();
        }

        int value = items.remove();
        System.out.println("Consumed: " + value + " | Buffer: " + items);
        notifyAll();

        return value;
    }
}

public class p7 {
    public static void main(String[] args) {
        Buffer buffer = new Buffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    buffer.produce(i);
                    Thread.sleep(300);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    buffer.consume();
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.setName("Producer");
        consumer.setName("Consumer");

        producer.start();
        consumer.start();
    }
}
