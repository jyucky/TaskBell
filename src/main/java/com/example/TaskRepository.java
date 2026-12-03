package com.example;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import com.example.MainController.TaskItem;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;

public class TaskRepository {
    private static final String FILE_PATH = "TaskData.json";

    private final ObjectMapper mapper = JsonMapper.builder()
        .findAndAddModules()
        .build();

    public void add(List<TaskItem> taskItems, TaskItem newTaskItem) {
        taskItems.add(newTaskItem);
    }

    public void save(List<TaskItem> taskItems) {
        try {
            String jsonData = mapper.writeValueAsString(taskItems);
            Files.writeString(Path.of(FILE_PATH), jsonData);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<TaskItem> load() {
        if (!Files.exists(Path.of(FILE_PATH))) {
            return null;
        }
        try{
            String jsonData = Files.readString(Path.of(FILE_PATH));
            return mapper.readValue(jsonData, new TypeReference<List<TaskItem>>() {});
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public void delete(List<TaskItem> taskItems, TaskItem selectedTaskItem){
        if (selectedTaskItem != null) {
            taskItems.remove(selectedTaskItem);
        }
    }
}
