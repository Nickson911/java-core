package org.example;

public class BlockingQueue<T> {
    private final T[] queue;
    private int head = 0;      // извлечения
    private int tail = 0;      // добавления
    private int size = 0;      // текущее количество элементов
    private final int capacity;

    @SuppressWarnings("unchecked")
    public BlockingQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
        this.queue = (T[]) new Object[capacity];
    }

    public synchronized void enqueue(T element) throws InterruptedException {
        while (size == capacity) {
            wait();
        }

        queue[tail] = element;
        tail = (tail + 1) % capacity;
        size++;
        notifyAll();
    }

    public synchronized T dequeue() throws InterruptedException {
        while (size == 0) {
            wait();
        }

        T element = queue[head];
        queue[head] = null;
        head = (head + 1) % capacity;
        size--;
        notifyAll();
        return element;
    }

    public synchronized int size() {
        return size;
    }
}
