package com.github.gnodet.test;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class QueueTest {

    @Test
    void newQueueIsEmpty() {
        Queue<String> queue = new Queue<>();
        assertTrue(queue.isEmpty());
    }

    @Test
    void enqueueMakesQueueNonEmpty() {
        Queue<String> queue = new Queue<>();
        queue.enqueue("a");
        assertFalse(queue.isEmpty());
    }

    @Test
    void dequeueReturnsFirstEnqueuedElement() {
        Queue<Integer> queue = new Queue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        assertEquals(1, queue.dequeue());
    }

    @Test
    void dequeueRemovesElement() {
        Queue<Integer> queue = new Queue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.dequeue();
        assertEquals(2, queue.dequeue());
    }

    @Test
    void peekReturnsFirstWithoutRemoving() {
        Queue<String> queue = new Queue<>();
        queue.enqueue("a");
        queue.enqueue("b");
        assertEquals("a", queue.peek());
        assertEquals("a", queue.peek());
    }

    @Test
    void dequeueOnEmptyThrows() {
        Queue<String> queue = new Queue<>();
        assertThrows(NoSuchElementException.class, queue::dequeue);
    }

    @Test
    void peekOnEmptyThrows() {
        Queue<String> queue = new Queue<>();
        assertThrows(NoSuchElementException.class, queue::peek);
    }

    @Test
    void queueIsEmptyAfterDequeueingAllElements() {
        Queue<String> queue = new Queue<>();
        queue.enqueue("a");
        queue.dequeue();
        assertTrue(queue.isEmpty());
    }

    @Test
    void maintainsFifoOrder() {
        Queue<Integer> queue = new Queue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        assertEquals(1, queue.dequeue());
        assertEquals(2, queue.dequeue());
        assertEquals(3, queue.dequeue());
    }
}
