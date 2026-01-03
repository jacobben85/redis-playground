package com.jacob.spring_redis;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloControllerTest {

    @Test
    void helloReturnsHelloWorld() {
        HelloController controller = new HelloController();
        assertEquals("Hello, World!", controller.hello());
    }

}
