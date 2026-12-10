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
    private final Map<String, TaskState> tasks = new ConcurrentHashMap<>();
    private final Map<String, Instant> wakeSchedule = new ConcurrentHashMap<>();

    public TaskScheduler(Duration pollInterval) {
        if (pollInterval == null || pollInterval.isNegative() || pollInterval.isZero()) {
            throw new IllegalArgumentException("Poll interval must be positive");
        }
        this.pollInterval = pollInterval;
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
}
