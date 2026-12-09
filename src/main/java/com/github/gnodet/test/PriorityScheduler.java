package com.github.gnodet.test;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class PriorityScheduler<T> {

    private final Map<Integer, Queue<T>> queues = new LinkedHashMap<>();
    private final int[] priorities;

    public PriorityScheduler(int... priorities) {
        if (priorities.length == 0) {
            throw new IllegalArgumentException("At least one priority level is required");
        }
        int[] sorted = priorities.clone();
        java.util.Arrays.sort(sorted);
        this.priorities = new int[sorted.length];
        for (int i = 0; i < sorted.length; i++) {
            this.priorities[i] = sorted[sorted.length - 1 - i];
        }
        for (int p : this.priorities) {
            queues.put(p, new Queue<>());
        }
    }

    public void schedule(T task, int priority) {
        Queue<T> queue = queues.get(priority);
        if (queue == null) {
            throw new IllegalArgumentException("Unknown priority level: " + priority);
        }
        queue.enqueue(task);
    }

    public T next() {
        for (int p : priorities) {
            Queue<T> queue = queues.get(p);
            if (!queue.isEmpty()) {
                return queue.dequeue();
            }
        }
        throw new NoSuchElementException("No tasks scheduled");
    }

    public T peek() {
        for (int p : priorities) {
            Queue<T> queue = queues.get(p);
            if (!queue.isEmpty()) {
                return queue.peek();
            }
        }
        throw new NoSuchElementException("No tasks scheduled");
    }

    public boolean hasTasks() {
        for (int p : priorities) {
            if (!queues.get(p).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasTasks(int priority) {
        Queue<T> queue = queues.get(priority);
        if (queue == null) {
            throw new IllegalArgumentException("Unknown priority level: " + priority);
        }
        return !queue.isEmpty();
    }
}
