package com.pro.smart_tast_manager.model;

public class Task {

    private int id;
    private String title;
    private String description;
    private String completed;

    public Task(int id,String title,String description,String completed){
        this.id=id;
        this.title=title;
        this.description=description;
        this.completed=completed;
    }


}
