package org.example;

public class Main {
    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new BlockingQueue<>(5);

        Thread producer1 = new Thread(() -> {
            try {
                for (int i = 1; i <= 15; i++) {
                    System.out.println("Producer 1: adding Task-" + i);
                    queue.enqueue(i);
                    Thread.sleep(300);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread producer2 = new Thread(() -> {
            try {
                for (int i = 1; i <= 8; i++) {
                    System.out.println("Producer 2: adding Job-" + i);
                    queue.enqueue(i);
                    Thread.sleep(400);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer1 = new Thread(() -> {
            try {
                for (int i = 0; i < 12; i++) {
                    int value = queue.dequeue();
                    System.out.println("Consumer 1: got " + value +
                            " (queue size: " + queue.size() + ")");
                    Thread.sleep(600);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer2 = new Thread(() -> {
            try {
                for (int i = 0; i < 11; i++) {
                    int value = queue.dequeue();
                    System.out.println("Consumer 2: got " + value +
                            " (queue size: " + queue.size() + ")");
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer1.start();
        producer2.start();
        consumer1.start();
        consumer2.start();
    }
}

