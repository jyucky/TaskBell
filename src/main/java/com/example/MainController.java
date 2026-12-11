package com.example;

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
    private TableColumn<TaskItem, Boolean> completedColumn;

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

    private final TaskRepository taskRepository = new TaskRepository();

    @FXML
    private void initialize() {
        deadlineColumn.setCellValueFactory(new PropertyValueFactory<TaskItem, LocalDate>("deadline"));
        priorityColumn.setCellValueFactory(new PropertyValueFactory<TaskItem, Integer>("priority"));
        courseColumn.setCellValueFactory(new PropertyValueFactory<TaskItem, String>("course"));
        contentColumn.setCellValueFactory(new PropertyValueFactory<TaskItem, String>("content"));
        completedColumn.setCellValueFactory(new PropertyValueFactory<TaskItem, Boolean>("completed"));

        completedColumn.setCellFactory(col -> new CreateCheckbox());

        tableView.getItems().addAll(taskRepository.load()); //起動時の自動ロード

        DeadlineNotifier notifier = new DeadlineNotifier();
        notifier.deadlineNotify(tableView.getItems());

        // 追加ボタン
        addBtn.setOnAction(e -> {
            add();
        });

        // 保存ボタン
        saveBtn.setOnAction(e -> {
            taskRepository.save(tableView.getItems());
        });

        // 削除ボタン
        delBtn.setOnAction(e -> {
            TaskItem selectedItems = tableView.getSelectionModel().getSelectedItem();
            taskRepository.delete(tableView.getItems(), selectedItems);
            tableView.getSelectionModel().clearSelection();

        });
    };

    public void add() {
        LocalDate deadline = deadlinePicker.getValue();
        int priority = Integer.parseInt(priorityField.getText());
        String course = courseField.getText();
        String content = contentField.getText();

        if (deadline == null || course.isEmpty() || content.isEmpty()) {
            return;
        }
        TaskItem taskItem = new TaskItem(deadline, priority, course, content);
        taskRepository.add(tableView.getItems(), taskItem);

        // 入力文字をすべてクリア
        deadlinePicker.setValue(null);
        priorityField.clear();
        courseField.clear();
        contentField.clear();
    }
}
