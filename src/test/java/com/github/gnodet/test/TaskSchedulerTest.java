package com.github.gnodet.test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class TaskSchedulerTest {

    private static final Duration POLL_INTERVAL = Duration.ofSeconds(60);

    private final TaskScheduler scheduler = new TaskScheduler(POLL_INTERVAL);

    @Test
    void wakesImmediatelyWhenTransitioningToAwaitingReview() {
        scheduler.submit("task-1");
        scheduler.transition("task-1", TaskScheduler.TaskState.AWAITING_REVIEW);

        assertTrue(scheduler.shouldWakeImmediately("task-1"));
        assertEquals(Duration.ZERO, scheduler.getDelayUntilWake("task-1"));
    }

    @Test
    void wakesImmediatelyWhenTransitioningToDone() {
        scheduler.submit("task-2");
        scheduler.transition("task-2", TaskScheduler.TaskState.DONE);

        assertTrue(scheduler.shouldWakeImmediately("task-2"));
        assertEquals(Duration.ZERO, scheduler.getDelayUntilWake("task-2"));
    }

    @Test
    void delaysWakeWhenTransitioningToBlocked() {
        scheduler.submit("task-3");
        scheduler.transition("task-3", TaskScheduler.TaskState.BLOCKED);

        assertFalse(scheduler.shouldWakeImmediately("task-3"));
        assertTrue(scheduler.getDelayUntilWake("task-3").compareTo(Duration.ZERO) > 0);
    }

    @Test
    void delaysWakeWhenTransitioningToInProgress() {
        scheduler.submit("task-4");
        scheduler.transition("task-4", TaskScheduler.TaskState.AWAITING_REVIEW);
        scheduler.transition("task-4", TaskScheduler.TaskState.IN_PROGRESS);

        assertFalse(scheduler.shouldWakeImmediately("task-4"));
    }

    @ParameterizedTest
    @EnumSource(TaskScheduler.TaskState.class)
    void needsSlotOnlyForActiveStates(TaskScheduler.TaskState state) {
        boolean expected = state == TaskScheduler.TaskState.IN_PROGRESS
                || state == TaskScheduler.TaskState.BLOCKED;
        assertEquals(expected, scheduler.needsSlot(state));
    }

    @Test
    void noWakeScheduledBeforeTransition() {
        scheduler.submit("task-5");
        assertFalse(scheduler.shouldWakeImmediately("task-5"));
    }

    @Test
    void tracksTaskState() {
        scheduler.submit("task-6");
        assertEquals(TaskScheduler.TaskState.IN_PROGRESS, scheduler.getState("task-6"));

        scheduler.transition("task-6", TaskScheduler.TaskState.DONE);
        assertEquals(TaskScheduler.TaskState.DONE, scheduler.getState("task-6"));
    }

    @Test
    void throwsOnUnknownTaskTransition() {
        assertThrows(IllegalArgumentException.class,
                () -> scheduler.transition("unknown", TaskScheduler.TaskState.DONE));
    }

    @Test
    void throwsOnInvalidPollInterval() {
        assertThrows(IllegalArgumentException.class,
                () -> new TaskScheduler(Duration.ZERO));
        assertThrows(IllegalArgumentException.class,
                () -> new TaskScheduler(Duration.ofSeconds(-1)));
        assertThrows(IllegalArgumentException.class,
                () -> new TaskScheduler(null));
    }

    @Test
    void pollIntervalIsPreserved() {
        assertEquals(POLL_INTERVAL, scheduler.getPollInterval());
    }

    @Test
    void multipleTasksAreIndependent() {
        scheduler.submit("a");
        scheduler.submit("b");

        scheduler.transition("a", TaskScheduler.TaskState.DONE);
        scheduler.transition("b", TaskScheduler.TaskState.BLOCKED);

        assertTrue(scheduler.shouldWakeImmediately("a"));
        assertFalse(scheduler.shouldWakeImmediately("b"));
    }
}
