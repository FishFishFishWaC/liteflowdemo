package com.demo.demo;

import com.demo.demo.controller.HelloController;
import com.demo.demo.controller.LiteFlowController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {

    @Autowired
    HelloController helloController;
    @Autowired
    LiteFlowController liteFlowController;

    @Test
    void contextLoads() {
        String hello = helloController.hello();
        System.out.println("hello = " + hello);
    }
    @Test
    void test1() {
        String testFlow1 = liteFlowController.testFlow1();
        System.out.println("testFlow1 = " + testFlow1);
    }
    @Test
    void test2() {
        String testFlow1 = liteFlowController.testFlow();
        System.out.println("testFlow1 = " + testFlow1);
    }
}
