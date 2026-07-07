package com.pro.smart_tast_manager.repository;

import com.pro.smart_tast_manager.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {

    List<Task> tasks =  new ArrayList<>();

    public void addTask(Task task){
        tasks.add(task);
    }

    public List<Task> findAll(){
        return tasks;
    }
}
