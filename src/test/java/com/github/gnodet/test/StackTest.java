package com.github.gnodet.test;

import org.junit.jupiter.api.Test;

import java.util.EmptyStackException;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    @Test
    void newStackIsEmpty() {
        Stack<Integer> stack = new Stack<>();
        assertTrue(stack.isEmpty());
    }

    @Test
    void pushMakesStackNonEmpty() {
        Stack<String> stack = new Stack<>();
        stack.push("a");
        assertFalse(stack.isEmpty());
    }

    @Test
    void popReturnsLastPushedItem() {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        assertEquals(2, stack.pop());
    }

    @Test
    void popRemovesItem() {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.pop();
        assertEquals(1, stack.pop());
    }

    @Test
    void popOnEmptyStackThrows() {
        Stack<Integer> stack = new Stack<>();
        assertThrows(EmptyStackException.class, stack::pop);
    }

    @Test
    void peekReturnsTopWithoutRemoving() {
        Stack<String> stack = new Stack<>();
        stack.push("x");
        assertEquals("x", stack.peek());
        assertFalse(stack.isEmpty());
    }

    @Test
    void peekOnEmptyStackThrows() {
        Stack<Integer> stack = new Stack<>();
        assertThrows(EmptyStackException.class, stack::peek);
    }

    @Test
    void pushAndPopMultipleItems() {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        assertEquals(30, stack.pop());
        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
        assertTrue(stack.isEmpty());
    }
}
