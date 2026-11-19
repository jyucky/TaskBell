package com.example;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class TaskItem {
    private final StringProperty deadline = new SimpleStringProperty();
    private final StringProperty priority = new SimpleStringProperty();
    private final StringProperty course = new SimpleStringProperty();
    private final StringProperty content = new SimpleStringProperty();
    private final BooleanProperty complete = new SimpleBooleanProperty(false);

    public TaskItem(String deadline, String priority, String course, String content) {
        this.deadline.set(deadline);
        this.priority.set(priority);
        this.course.set(course);
        this.content.set(content);
    }

    public StringProperty deadlineProperty() { return deadline; }
    public StringProperty priorityProperty() { return priority; }
    public StringProperty courseProperty() { return course; }
    public StringProperty contentProperty() { return content; }
    public BooleanProperty completeProperty() { return complete; }
}
