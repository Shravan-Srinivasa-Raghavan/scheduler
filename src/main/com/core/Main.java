package com.core;

import com.task.Task;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello there");
        createTask();
    }
    public static int return4(){
        return 4;
    }

    public static void createTask(){
        Task task = new Task(3);
        System.out.println("Created a task successfully");
    }
}