package com.example.demo_camunda.delegate.off_request;

import com.example.demo_camunda.entity.OffRequest;
import com.example.demo_camunda.repository.OffRequestRepository;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AssignAdminDelegate implements JavaDelegate {

    private final OffRequestRepository offRequestRepository;

    public AssignAdminDelegate(OffRequestRepository offRequestRepository) {
        this.offRequestRepository = offRequestRepository;
    }

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        Long offRequestId = (Long) delegateExecution.getVariable("offRequestId");

        Optional<OffRequest> offRequestOptional = offRequestRepository.findById(offRequestId);

        if (offRequestOptional.isPresent()) {
            OffRequest offRequest = offRequestOptional.get();
            offRequest.setStatus("ADMIN_APPROVE");
            offRequestRepository.save(offRequest);
//            delegateExecution.setVariable("adminUser","admin");
        }
    }
}
