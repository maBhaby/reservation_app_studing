package com.task.project.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Task {
    private Long id;
    private String taskName;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public Long getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(Long creatorId) {
        this.creatorId = creatorId;
    }

    public Long getAssigneeUserId() {
        return assigneeUserId;
    }

    public void setAssigneeUserId(Long assigneeUserId) {
        this.assigneeUserId = assigneeUserId;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public Task(Long id, TaskPriority priority, LocalDate deadlineDate, TaskStatus status, LocalDateTime startDate, Long assigneeUserId, Long creatorId, String taskName) {
        this.id = id;
        this.priority = priority;
        this.deadlineDate = deadlineDate;
        this.status = status;
        this.startDate = startDate;
        this.assigneeUserId = assigneeUserId;
        this.creatorId = creatorId;
        this.taskName = taskName;
    }

    public LocalDate getDeadlineDate() {
        return deadlineDate;
    }

    public void setDeadlineDate(LocalDate deadlineDate) {
        this.deadlineDate = deadlineDate;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }

    private Long creatorId;
    private Long assigneeUserId;
    private TaskStatus status;
    private LocalDateTime startDate;
    private LocalDate deadlineDate;
    private TaskPriority priority;
}
