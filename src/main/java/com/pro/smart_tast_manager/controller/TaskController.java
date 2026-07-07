package com.pro.smart_tast_manager.controller;

import com.pro.smart_tast_manager.service.TaskService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {

    public final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService=taskService;
    }



    @GetMapping("/hello")
    public String hello(){
        return "Welcome to Task Manager";
    }
}
