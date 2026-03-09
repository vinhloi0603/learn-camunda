package com.example.demo_camunda.controller;

import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/off-request")
public class OffRequestController {
    private final RuntimeService runtimeService;

    public OffRequestController(RuntimeService runtimeService) {
        this.runtimeService = runtimeService;
    }

    @PostMapping("/start")
    public String startLeaveProcess() {
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("Process_15f7hyt");
        return "Process started";
    }

}
