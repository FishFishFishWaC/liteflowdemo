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
    void demoFlow() {
        String demoFlow = liteFlowController.demoFlow();
        System.out.println("demoFlow = " + demoFlow);
    }
    @Test
    void test() {
        String testFlow = liteFlowController.testFlow();
        System.out.println("testFlow = " + testFlow);
    }
    @Test
    void test1() {
        String testFlow = liteFlowController.testFlow1();
        System.out.println("testFlow = " + testFlow);
    }
}
