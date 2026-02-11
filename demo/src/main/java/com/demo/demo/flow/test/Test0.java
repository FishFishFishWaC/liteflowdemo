package com.demo.demo.flow.test;

import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;

@LiteflowComponent("Test0")
public class Test0 extends NodeComponent {
    @Override
    public void process() {
        System.out.println("Test0...." );
    }
}
