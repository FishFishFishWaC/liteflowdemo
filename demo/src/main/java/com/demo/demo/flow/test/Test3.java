package com.demo.demo.flow.test;

import cn.hutool.core.collection.CollUtil;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeIteratorComponent;

import java.util.ArrayList;
import java.util.Iterator;

@LiteflowComponent("Test3")
public class Test3 extends NodeIteratorComponent {

    @Override
    public Iterator<?> processIterator() {
        String currLoopObj = this.getCurrLoopObj();
        System.out.println("Test3....线程名称"+Thread.currentThread().getName()+"当前元素"+currLoopObj);
        ArrayList<String> strings = CollUtil.newArrayList("Aa", "Bb", "Cc", "Dd", "Ee", "Ff");
        return strings.iterator();
    }
}
