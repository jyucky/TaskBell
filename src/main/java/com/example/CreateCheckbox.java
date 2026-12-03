package com.example;

import javafx.geometry.Pos;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TableCell;

public class CreateCheckbox extends TableCell<TaskItem, Boolean> {
    private final CheckBox completedCheckBox = new CheckBox();
        {
            setAlignment(Pos.CENTER);
            completedCheckBox.setOnAction(event -> {
                TaskItem taskItem = getTableView().getItems().get(getIndex());
                taskItem.setCompleted(completedCheckBox.isSelected());
            });
        }

        @Override
        protected void updateItem(Boolean isCompleted, boolean empty) {
            super.updateItem(isCompleted, empty);
            if (empty) {
                setGraphic(null);
            } else {
                completedCheckBox.setSelected(isCompleted);
                setGraphic(completedCheckBox);
            }
        }
}
