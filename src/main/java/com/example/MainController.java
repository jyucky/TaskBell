package com.example;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {
    @FXML
    private TableView<TaskItem> tableView;

    @FXML
    private TableColumn<TaskItem, LocalDate> deadlineColumn;

    @FXML
    private TableColumn<TaskItem, Integer> priorityColumn;

    @FXML
    private TableColumn<TaskItem, String> courseColumn;

    @FXML
    private TableColumn<TaskItem, String> contentColumn;

    @FXML
    private TableColumn completeColumn;

    @FXML
    private Label dealinelabel;

    @FXML
    private Label priorityLabel;

    @FXML
    private Label courseLabel;

    @FXML
    private Label contentLabel;

    @FXML
    private DatePicker deadlinePicker;

    @FXML
    private TextField priorityField;

    @FXML
    private TextField courseField;

    @FXML
    private TextField contentField;

    @FXML
    private Button addBtn;

    @FXML
    private Button saveBtn;

    public class TaskItem {
        private LocalDate deadline;
        private int priority;
        private String course;
        private String content;

        public TaskItem(LocalDate deadline, int priority, String course, String content) {
            this.deadline = deadline;
            this.priority = priority;
            this.course = course;
            this.content = content;
        }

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
    }

    private static String FILE_PATH = "TaskData.json";

    @FXML
    private void initialize() {
        deadlineColumn.setCellValueFactory(new PropertyValueFactory<TaskItem, LocalDate>("deadline"));
        priorityColumn.setCellValueFactory(new PropertyValueFactory<TaskItem, Integer>("priority"));
        courseColumn.setCellValueFactory(new PropertyValueFactory<TaskItem, String>("course"));
        contentColumn.setCellValueFactory(new PropertyValueFactory<TaskItem, String>("content"));

        addBtn.setOnAction(e -> {
            LocalDate deadline = deadlinePicker.getValue();
            int priority = Integer.parseInt(priorityField.getText());
            String course = courseField.getText();
            String content = contentField.getText();

            TaskItem taskItem = new TaskItem(deadline, priority, course, content);
            tableView.getItems().add(taskItem);

            // 入力文字をすべてクリア
            deadlinePicker.setValue(null);
            priorityField.clear();
            courseField.clear();
            contentField.clear();
        });

        saveBtn.setOnAction(e -> {
            tableView.getItems().forEach(item -> {
                save(item.getDeadline(), item.getPriority(), item.getCourse(), item.getContent());
            });

        });

    };

    public void save(LocalDate deadline, int priority, String course, String content) {
        String saveData = """
                    {
                        "deadline": "%s",
                        "priority": %d,
                        "course": "%s",
                        "content": "%s"
                    }
                """.formatted(deadline, priority, course, content);

        try {
            Files.writeString(Path.of(FILE_PATH), saveData);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
