package com.projeckt.dataapi.Controller;

import com.projeckt.dataapi.DTO.ProcessRequest;
import com.projeckt.dataapi.DTO.ProcessResponse;
import com.projeckt.dataapi.Service.ProcessService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class TransformController {
    private final ProcessService processService;


    @PostMapping("/transform")
    public ProcessResponse transform(
            @RequestHeader(value = "X-Internal-Token",required = false) String token,
            @RequestBody ProcessRequest processRequest
            ){
      return processService.transform(token,processRequest);

    }
}
