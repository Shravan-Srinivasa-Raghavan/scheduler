package com.task;

/**
 * The base task class
 */
public class Task {
    private final long duration;

    public Task(long duration){
        this.duration = duration;
    }

    public long duration(){
        return duration;
    }
}
