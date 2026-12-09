package com.github.gnodet.test;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class PrioritySchedulerTest {

    private static final int HIGH = 10;
    private static final int MEDIUM = 5;
    private static final int LOW = 1;

    @Test
    void newSchedulerHasNoTasks() {
        PriorityScheduler<String> scheduler = new PriorityScheduler<>(HIGH, MEDIUM, LOW);
        assertFalse(scheduler.hasTasks());
    }

    @Test
    void scheduleAddsTask() {
        PriorityScheduler<String> scheduler = new PriorityScheduler<>(HIGH, MEDIUM, LOW);
        scheduler.schedule("task1", MEDIUM);
        assertTrue(scheduler.hasTasks());
    }

    @Test
    void nextReturnsHighestPriorityTask() {
        PriorityScheduler<String> scheduler = new PriorityScheduler<>(HIGH, MEDIUM, LOW);
        scheduler.schedule("low-task", LOW);
        scheduler.schedule("high-task", HIGH);
        scheduler.schedule("medium-task", MEDIUM);
        assertEquals("high-task", scheduler.next());
    }

    @Test
    void nextReturnsFifoWithinSamePriority() {
        PriorityScheduler<String> scheduler = new PriorityScheduler<>(HIGH, MEDIUM, LOW);
        scheduler.schedule("first", MEDIUM);
        scheduler.schedule("second", MEDIUM);
        scheduler.schedule("third", MEDIUM);
        assertEquals("first", scheduler.next());
        assertEquals("second", scheduler.next());
        assertEquals("third", scheduler.next());
    }

    @Test
    void nextDrainsHighPriorityBeforeLow() {
        PriorityScheduler<String> scheduler = new PriorityScheduler<>(HIGH, LOW);
        scheduler.schedule("low1", LOW);
        scheduler.schedule("high1", HIGH);
        scheduler.schedule("high2", HIGH);
        scheduler.schedule("low2", LOW);
        assertEquals("high1", scheduler.next());
        assertEquals("high2", scheduler.next());
        assertEquals("low1", scheduler.next());
        assertEquals("low2", scheduler.next());
    }

    @Test
    void nextOnEmptyThrows() {
        PriorityScheduler<String> scheduler = new PriorityScheduler<>(HIGH, LOW);
        assertThrows(NoSuchElementException.class, scheduler::next);
    }

    @Test
    void peekReturnsHighestPriorityWithoutRemoving() {
        PriorityScheduler<String> scheduler = new PriorityScheduler<>(HIGH, LOW);
        scheduler.schedule("low-task", LOW);
        scheduler.schedule("high-task", HIGH);
        assertEquals("high-task", scheduler.peek());
        assertEquals("high-task", scheduler.peek());
    }

    @Test
    void peekOnEmptyThrows() {
        PriorityScheduler<String> scheduler = new PriorityScheduler<>(HIGH, LOW);
        assertThrows(NoSuchElementException.class, scheduler::peek);
    }

    @Test
    void hasTasksForSpecificPriority() {
        PriorityScheduler<String> scheduler = new PriorityScheduler<>(HIGH, MEDIUM, LOW);
        scheduler.schedule("task", MEDIUM);
        assertFalse(scheduler.hasTasks(HIGH));
        assertTrue(scheduler.hasTasks(MEDIUM));
        assertFalse(scheduler.hasTasks(LOW));
    }

    @Test
    void scheduleWithUnknownPriorityThrows() {
        PriorityScheduler<String> scheduler = new PriorityScheduler<>(HIGH, LOW);
        assertThrows(IllegalArgumentException.class, () -> scheduler.schedule("task", 999));
    }

    @Test
    void hasTasksWithUnknownPriorityThrows() {
        PriorityScheduler<String> scheduler = new PriorityScheduler<>(HIGH, LOW);
        assertThrows(IllegalArgumentException.class, () -> scheduler.hasTasks(999));
    }

    @Test
    void constructorRequiresAtLeastOnePriority() {
        assertThrows(IllegalArgumentException.class, PriorityScheduler::new);
    }

    @Test
    void emptyAfterDrainingAllTasks() {
        PriorityScheduler<String> scheduler = new PriorityScheduler<>(HIGH, LOW);
        scheduler.schedule("a", HIGH);
        scheduler.schedule("b", LOW);
        scheduler.next();
        scheduler.next();
        assertFalse(scheduler.hasTasks());
    }

    @Test
    void priorityOrderIsIndependentOfConstructorArgOrder() {
        PriorityScheduler<String> scheduler = new PriorityScheduler<>(LOW, HIGH, MEDIUM);
        scheduler.schedule("low", LOW);
        scheduler.schedule("high", HIGH);
        scheduler.schedule("medium", MEDIUM);
        assertEquals("high", scheduler.next());
        assertEquals("medium", scheduler.next());
        assertEquals("low", scheduler.next());
    }
}
