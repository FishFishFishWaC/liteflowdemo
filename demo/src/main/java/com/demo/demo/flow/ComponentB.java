package com.demo.demo.flow;

import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;

@LiteflowComponent("b")
public class ComponentB extends NodeComponent {

    @Override
    public void process() {
        System.out.println("执行节点B");
    }
}
