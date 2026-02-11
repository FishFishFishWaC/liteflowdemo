package com.demo.demo.flow.test;

import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;

@LiteflowComponent("Test4")
public class Test4 extends NodeComponent {
    @Override
    public void process() {
        String item2 = this.getCurrLoopObj();
        String item1 = this.getPreNLoopObj(1);
        System.out.println("Test4....线程名称"+Thread.currentThread().getName()+"最外层："+item1+"内层："+item2);
    }
}
