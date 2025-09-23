package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class HelloControllerTest {

    @Test
    public void testGreet() {
        HelloController controller = new HelloController();
        String result = controller.greet("Tharun");
        assertEquals("Hello, Tharun!", result);
    }
}
