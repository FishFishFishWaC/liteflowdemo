package com.demo.demo.flow.test;

import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;

@LiteflowComponent("Test1")
public class Test1 extends NodeComponent {
    @Override
    public void process() {
        System.out.println("Test1...." );
    }
}
