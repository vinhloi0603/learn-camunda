package com.example.demo_camunda.delegate.off_request;

import com.example.demo_camunda.entity.OffRequest;
import com.example.demo_camunda.repository.OffRequestRepository;
import lombok.NoArgsConstructor;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class CreateOffRequestDelegate implements JavaDelegate {

    private final OffRequestRepository offRequestRepository;

    public CreateOffRequestDelegate(OffRequestRepository offRequestRepository) {
        this.offRequestRepository = offRequestRepository;
    }

    @Override
    public void execute(DelegateExecution delegateExecution) throws Exception {
        OffRequest offRequest = OffRequest.builder()
                .fullName("Employee 1")
                .reason("Nghỉ phép")
                .requestDate(Instant.now())
                .status("PENDING")
                .build();
        offRequestRepository.save(offRequest);
        delegateExecution.setVariable("offRequestId", offRequest.getId());
    }
}
