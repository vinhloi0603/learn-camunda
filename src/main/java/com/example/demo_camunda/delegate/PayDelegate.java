package com.example.demo_camunda.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PayDelegate implements JavaDelegate {
    Logger log = LoggerFactory.getLogger(PayDelegate.class);

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        Boolean approved = (Boolean) delegateExecution.getVariable("approved");

        log.info("Approved: {}",approved);
        delegateExecution.setVariable("paymentStatus","SUCCESS");
    }
}
