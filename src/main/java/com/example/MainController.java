package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class MainController {
    @FXML
    private TableView tableView;

    @FXML
    private TableColumn deadline;

    @FXML
    private TableColumn priority;

    @FXML
    private TableColumn course;

    @FXML
    private TableColumn content;

    @FXML
    private TableColumn complete;

    @FXML
    private Label dealinelabel;

    @FXML
    private Label priorityLabel;

    @FXML
    private Label CourseLabel;

    @FXML
    private Label contentLabel;

    @FXML
    private TextField deadlineField;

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
    private void initialize() {

    }
}
