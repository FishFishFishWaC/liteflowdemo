package com.demo.demo.controller;

import com.yomahub.liteflow.core.FlowExecutor;
import com.yomahub.liteflow.flow.LiteflowResponse;
import com.yomahub.liteflow.util.JsonUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class LiteFlowController {

    @Autowired
    private FlowExecutor flowExecutor;

    @GetMapping("/flow/demoFlow")
    public String demoFlow() {
        LiteflowResponse liteflowResponse = flowExecutor.execute2Resp("demoFlow", "ctx");
        return liteflowResponse.toString();
    }
    @GetMapping("/flow/test")
    public String testFlow() {
        return flowExecutor.execute2Resp("test", "ctx").toString();
    }
    @GetMapping("/flow/test1")
    public String testFlow1() {
        return flowExecutor.execute2Resp("test1", "ctx").toString();
    }
}
