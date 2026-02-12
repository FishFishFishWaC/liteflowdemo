package com.demo.demo.flow.test;

import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeBooleanComponent;
import com.yomahub.liteflow.core.NodeComponent;

@LiteflowComponent("TestIf5")
public class TestIf5 extends NodeBooleanComponent {


    @Override
    public boolean processBoolean(){

            String item2 = this.getCurrLoopObj();
            String item1 = this.getPreNLoopObj(1);
            System.out.println("TestIf5....线程名称"+Thread.currentThread().getName()+"最外层："+item1+"内层："+item2);
            return true;
    }
}
