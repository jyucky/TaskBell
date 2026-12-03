package com.example;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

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

    @FXML
    private Button delBtn;

    public static class TaskItem {
        private LocalDate deadline;
        private int priority;
        private String course;
        private String content;

        public TaskItem() { }

        public TaskItem(LocalDate deadline, int priority, String course, String content) {
            this.deadline = deadline;
            this.priority = priority;
            this.course = course;
            this.content = content;
        }

        //getter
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

        //setter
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
    }

    private static final String FILE_PATH = "TaskData.json";

    private final ObjectMapper mapper = JsonMapper.builder()
        .findAndAddModules()
        .build();

    @FXML
    private void initialize() {
        deadlineColumn.setCellValueFactory(new PropertyValueFactory<TaskItem, LocalDate>("deadline"));
        priorityColumn.setCellValueFactory(new PropertyValueFactory<TaskItem, Integer>("priority"));
        courseColumn.setCellValueFactory(new PropertyValueFactory<TaskItem, String>("course"));
        contentColumn.setCellValueFactory(new PropertyValueFactory<TaskItem, String>("content"));

        load(); //起動時の自動ロード

        //追加ボタン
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

        //保存ボタン
        saveBtn.setOnAction(e -> {
            save(tableView.getItems());
        });

        //削除ボタン
        delBtn.setOnAction(e -> {
            delete();
        });
    };

    public void save(List<TaskItem> taskItems) {
        try {
            String jsonData = mapper.writeValueAsString(taskItems);
            Files.writeString(Path.of(FILE_PATH), jsonData);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void load(){
        if (!Files.exists(Path.of(FILE_PATH))) {
            return;
        }
        try{
            String jsonData = Files.readString(Path.of(FILE_PATH));
            List<TaskItem> taskItems = mapper.readValue(jsonData, new TypeReference<List<TaskItem>>() {});
            tableView.getItems().addAll(taskItems);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(){
        TaskItem selectedItems = tableView.getSelectionModel().getSelectedItem();
        if (selectedItems != null) {
            tableView.getItems().remove(selectedItems);
            tableView.getSelectionModel().clearSelection();
        }
    }
}
