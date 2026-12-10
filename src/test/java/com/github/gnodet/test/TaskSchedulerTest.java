package com.github.gnodet.test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.time.Duration;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class TaskSchedulerTest {

    private static final Duration POLL_INTERVAL = Duration.ofSeconds(60);

    private final TaskScheduler scheduler = new TaskScheduler(POLL_INTERVAL);

    // --- Wake-after-session behavior ---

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

    @Test
    void sessionEndWakesImmediatelyForNonSlotStates() {
        scheduler.submit("task-session-1");
        scheduler.onSessionEnd("task-session-1", TaskScheduler.TaskState.AWAITING_REVIEW);
        assertTrue(scheduler.shouldWakeImmediately("task-session-1"),
                "Session ending with AWAITING_REVIEW should wake immediately");

        scheduler.submit("task-session-2");
        scheduler.onSessionEnd("task-session-2", TaskScheduler.TaskState.DONE);
        assertTrue(scheduler.shouldWakeImmediately("task-session-2"),
                "Session ending with DONE should wake immediately");
    }

    @Test
    void sessionEndDelaysWakeForSlotStates() {
        scheduler.submit("task-session-3");
        scheduler.onSessionEnd("task-session-3", TaskScheduler.TaskState.BLOCKED);
        assertFalse(scheduler.shouldWakeImmediately("task-session-3"),
                "Session ending with BLOCKED should not wake immediately");
    }

    // --- Full tick schedule ---

    @Test
    void fullTickScheduleIsIndependentOfImmediateWakes() {
        Instant tickBefore = scheduler.getNextFullTickTime();
        assertNotNull(tickBefore);

        scheduler.submit("t1");
        scheduler.onSessionEnd("t1", TaskScheduler.TaskState.DONE);

        Instant tickAfter = scheduler.getNextFullTickTime();
        assertEquals(tickBefore, tickAfter,
                "Immediate wake from session end must not change the full tick schedule");
    }

    @Test
    void advanceFullTickResetsToNextInterval() {
        Instant before = scheduler.getNextFullTickTime();
        scheduler.advanceFullTick();
        Instant after = scheduler.getNextFullTickTime();

        assertTrue(after.isAfter(before) || after.equals(before),
                "Advanced full tick should be at or after the previous one");
        Duration untilNext = Duration.between(Instant.now(), after);
        assertTrue(untilNext.compareTo(POLL_INTERVAL) <= 0,
                "Next full tick should be at most one poll interval in the future");
        assertTrue(untilNext.compareTo(Duration.ZERO) > 0,
                "Next full tick should be in the future");
    }

    @Test
    void fullTickScheduleSetOnConstruction() {
        TaskScheduler fresh = new TaskScheduler(Duration.ofSeconds(30));
        Instant tick = fresh.getNextFullTickTime();
        assertNotNull(tick);
        Duration untilTick = Duration.between(Instant.now(), tick);
        assertTrue(untilTick.compareTo(Duration.ofSeconds(30)) <= 0);
        assertTrue(untilTick.compareTo(Duration.ZERO) > 0);
    }

    // --- Worker caps and slot rules ---

    @Test
    void workerCapDefaultsToUnlimited() {
        assertEquals(Integer.MAX_VALUE, scheduler.getMaxWorkers());
    }

    @Test
    void workerCapIsEnforced() {
        TaskScheduler capped = new TaskScheduler(POLL_INTERVAL, 2);
        assertEquals(2, capped.getMaxWorkers());

        capped.submit("w1");
        capped.submit("w2");
        assertEquals(2, capped.getActiveWorkerCount());
        assertFalse(capped.canAcceptWork(),
                "Should not accept work when at max workers");
    }

    @Test
    void freedSlotAllowsNewWorker() {
        TaskScheduler capped = new TaskScheduler(POLL_INTERVAL, 2);
        capped.submit("w1");
        capped.submit("w2");
        assertFalse(capped.canAcceptWork());

        capped.onSessionEnd("w1", TaskScheduler.TaskState.DONE);
        assertTrue(capped.canAcceptWork(),
                "Should accept work after a session ends and frees a slot");
        assertEquals(1, capped.getActiveWorkerCount());
    }

    @Test
    void sessionEndToAwaitingReviewFreesSlot() {
        TaskScheduler capped = new TaskScheduler(POLL_INTERVAL, 1);
        capped.submit("w1");
        assertFalse(capped.canAcceptWork());

        capped.onSessionEnd("w1", TaskScheduler.TaskState.AWAITING_REVIEW);
        assertTrue(capped.canAcceptWork(),
                "AWAITING_REVIEW does not need a slot, so a new worker should be allowed");
    }

    @Test
    void blockedStateStillOccupiesSlot() {
        TaskScheduler capped = new TaskScheduler(POLL_INTERVAL, 1);
        capped.submit("w1");
        capped.onSessionEnd("w1", TaskScheduler.TaskState.BLOCKED);

        assertFalse(capped.canAcceptWork(),
                "BLOCKED still needs a slot, so no new worker should be allowed");
    }

    @Test
    void activeWorkerCountTracksInProgressOnly() {
        scheduler.submit("c1");
        scheduler.submit("c2");
        scheduler.submit("c3");
        assertEquals(3, scheduler.getActiveWorkerCount());

        scheduler.transition("c1", TaskScheduler.TaskState.DONE);
        scheduler.transition("c2", TaskScheduler.TaskState.AWAITING_REVIEW);
        assertEquals(1, scheduler.getActiveWorkerCount());
    }

    // --- Parameterized: needsSlot ---

    @ParameterizedTest
    @EnumSource(TaskScheduler.TaskState.class)
    void needsSlotOnlyForActiveStates(TaskScheduler.TaskState state) {
        boolean expected = state == TaskScheduler.TaskState.IN_PROGRESS
                || state == TaskScheduler.TaskState.BLOCKED;
        assertEquals(expected, scheduler.needsSlot(state));
    }

    // --- Basic state tracking ---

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
    void throwsOnInvalidMaxWorkers() {
        assertThrows(IllegalArgumentException.class,
                () -> new TaskScheduler(POLL_INTERVAL, 0));
        assertThrows(IllegalArgumentException.class,
                () -> new TaskScheduler(POLL_INTERVAL, -1));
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
