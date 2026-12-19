package com.core;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class MainTest {
    @Test
    public void testMain(){
        assertEquals("Constant is 4", 4, Main.return4());
    }
}
