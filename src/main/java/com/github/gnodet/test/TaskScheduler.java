package com.github.gnodet.test;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TaskScheduler {

    public enum TaskState {
        IN_PROGRESS,
        AWAITING_REVIEW,
        DONE,
        BLOCKED
    }

    private final Duration pollInterval;
    private final int maxWorkers;
    private final Map<String, TaskState> tasks = new ConcurrentHashMap<>();
    private final Map<String, Instant> wakeSchedule = new ConcurrentHashMap<>();
    private volatile Instant nextFullTick;

    public TaskScheduler(Duration pollInterval) {
        this(pollInterval, Integer.MAX_VALUE);
    }

    public TaskScheduler(Duration pollInterval, int maxWorkers) {
        if (pollInterval == null || pollInterval.isNegative() || pollInterval.isZero()) {
            throw new IllegalArgumentException("Poll interval must be positive");
        }
        if (maxWorkers < 1) {
            throw new IllegalArgumentException("Max workers must be at least 1");
        }
        this.pollInterval = pollInterval;
        this.maxWorkers = maxWorkers;
        this.nextFullTick = Instant.now().plus(pollInterval);
    }

    public void submit(String taskId) {
        tasks.put(taskId, TaskState.IN_PROGRESS);
        wakeSchedule.remove(taskId);
    }

    public void transition(String taskId, TaskState newState) {
        if (!tasks.containsKey(taskId)) {
            throw new IllegalArgumentException("Unknown task: " + taskId);
        }
        tasks.put(taskId, newState);
        if (needsSlot(newState)) {
            wakeSchedule.put(taskId, Instant.now().plus(pollInterval));
        } else {
            wakeSchedule.put(taskId, Instant.now());
        }
    }

    public void onSessionEnd(String taskId, TaskState newState) {
        transition(taskId, newState);
    }

    public boolean needsSlot(TaskState state) {
        return state == TaskState.IN_PROGRESS || state == TaskState.BLOCKED;
    }

    public boolean shouldWakeImmediately(String taskId) {
        Instant scheduled = wakeSchedule.get(taskId);
        if (scheduled == null) {
            return false;
        }
        return !scheduled.isAfter(Instant.now());
    }

    public Duration getDelayUntilWake(String taskId) {
        Instant scheduled = wakeSchedule.get(taskId);
        if (scheduled == null) {
            return Duration.ZERO;
        }
        Duration delay = Duration.between(Instant.now(), scheduled);
        return delay.isNegative() ? Duration.ZERO : delay;
    }

    public TaskState getState(String taskId) {
        return tasks.get(taskId);
    }

    public Duration getPollInterval() {
        return pollInterval;
    }

    public int getMaxWorkers() {
        return maxWorkers;
    }

    public long getActiveWorkerCount() {
        return tasks.values().stream()
                .filter(state -> state == TaskState.IN_PROGRESS)
                .count();
    }

    public long getSlotCount() {
        return tasks.values().stream()
                .filter(this::needsSlot)
                .count();
    }

    public boolean canAcceptWork() {
        return getSlotCount() < maxWorkers;
    }

    public Instant getNextFullTickTime() {
        return nextFullTick;
    }

    public void advanceFullTick() {
        this.nextFullTick = Instant.now().plus(pollInterval);
    }
}
