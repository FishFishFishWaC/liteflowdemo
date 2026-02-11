package com.demo.demo.flow;

import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import com.yomahub.liteflow.core.ScriptComponent;

@LiteflowComponent("a")
public class ComponentA extends NodeComponent {

    @Override
    public void process() {
        System.out.println("执行节点A");
    }
}
