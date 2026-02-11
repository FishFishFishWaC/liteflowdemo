package com.demo.demo.flow.test;

import cn.hutool.core.collection.CollUtil;
import com.yomahub.liteflow.annotation.LiteflowComponent;
import com.yomahub.liteflow.core.NodeComponent;
import com.yomahub.liteflow.core.NodeIteratorComponent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@LiteflowComponent("Test2")
public class Test2 extends NodeIteratorComponent {


    @Override
    public Iterator<?> processIterator() {
        System.out.println("Test2...." );
        ArrayList<String> strings = CollUtil.newArrayList("A", "B", "C", "D", "E", "F");
        return strings.iterator();
    }
}
