package com.projeckt.dataapi.Service;

import com.projeckt.dataapi.DTO.ProcessRequest;
import com.projeckt.dataapi.DTO.ProcessResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProcessService {
    @Value("${internal.token}")
    private String iternalToken;
    @Value("${data-api.url}")
    private String dataApiUrl;

    public ProcessResponse transform(String token, ProcessRequest processRequest){
        if (!iternalToken.equals(token)){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        String transform = processRequest.text().toUpperCase();
        return new ProcessResponse(transform);
    }
}
