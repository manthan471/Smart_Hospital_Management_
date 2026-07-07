package com.example.bfhl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
public class BFHLController {

    @Autowired
    private BfhlService service;

    @PostMapping
    public ResponseDTO process(
            @RequestHeader(value = "X-Request-Id", required = false) String requestId,
            @RequestBody RequestDTO request) {

        if (requestId == null || requestId.isEmpty()) {
            requestId = "REQ-" + System.currentTimeMillis();
        }

        return service.processData(request, requestId);
    }
    
    @GetMapping("/health")
    public String health() {
        return "Service is running";
    }
}