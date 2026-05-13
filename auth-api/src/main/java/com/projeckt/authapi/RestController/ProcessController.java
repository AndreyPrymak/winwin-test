package com.projeckt.authapi.RestController;

import com.projeckt.authapi.DTO.ProcessDTO.ProcessRequest;
import com.projeckt.authapi.DTO.ProcessDTO.ProcessResponse;
import com.projeckt.authapi.Service.ProcessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProcessController {
    private final ProcessService processService;


    @PostMapping("/process")
    public ResponseEntity<ProcessResponse> process(
            @RequestBody ProcessRequest processRequest,
            Authentication authentication
            ){
        ProcessResponse processResponse =
                processService.process(processRequest, authentication.getName());
        return ResponseEntity.ok(processResponse);
    }
}
