package com.example;

import java.time.LocalDate;

public class TaskItem {
    private LocalDate deadline;
    private int priority;
    private String course;
    private String content;
    private boolean completed;

    public TaskItem() {
    }

    public TaskItem(LocalDate deadline, int priority, String course, String content) {
        this.deadline = deadline;
        this.priority = priority;
        this.course = course;
        this.content = content;
    }

    // getter
    public LocalDate getDeadline() {
        return deadline;
    }

    public int getPriority() {
        return priority;
    }

    public String getCourse() {
        return course;
    }

    public String getContent() {
        return content;
    }

    public boolean isCompleted() {
        return completed;
    }

    // setter
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setContent(String content) {
        this.content = content;
    }
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
