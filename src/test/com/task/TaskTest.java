package com.task;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TaskTest {
    @Test
    public void testTaskReturnsCorrectDuration(){
        Task task = new Task(4);
        assertEquals("Constant is 4", 4, task.duration());
    }
}
