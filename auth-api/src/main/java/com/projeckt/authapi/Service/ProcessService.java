package com.projeckt.authapi.Service;

import com.projeckt.authapi.DTO.ProcessDTO.ProcessRequest;
import com.projeckt.authapi.DTO.ProcessDTO.ProcessResponse;
import com.projeckt.authapi.Entity.ProcessingLog;
import com.projeckt.authapi.Entity.User;
import com.projeckt.authapi.Repository.ProcessingLogRepository;
import com.projeckt.authapi.Repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProcessService {
    private final UserRepository userRepository;
    private final ProcessingLogRepository processingLogRepository;
    private final RestClient restClient;

    @Value("${internal.token}")
    private String internalToken;

    @Value("${data-api.url}")
    private String dataApiUrl;

    public ProcessResponse process(ProcessRequest processRequest, String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        ProcessResponse processResponse = restClient.post()
                .uri(dataApiUrl+"/api/transform")
                .header("X-Internal-Token", internalToken)
                .body(processRequest)
                .retrieve()
                .body(ProcessResponse.class);

        ProcessingLog processingLog = new ProcessingLog();
        processingLog.setUser(user);
        processingLog.setInputText(processRequest.text());
        processingLog.setOutputText(processResponse.result());
        processingLog.setCreatedAt(LocalDateTime.now());

        processingLogRepository.save(processingLog);

        return processResponse;
    }
}
