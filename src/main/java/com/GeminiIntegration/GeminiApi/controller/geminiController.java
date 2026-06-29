package com.GeminiIntegration.GeminiApi.controller;

import com.GeminiIntegration.GeminiApi.apiinput;
import com.GeminiIntegration.GeminiApi.service.geminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class geminiController {

    @Autowired
    geminiService service;
    @PostMapping("/gemini")
    @CrossOrigin(origins = "*")
    public String getResponse(@RequestBody apiinput api)
    {
       return service.getResponse(api.getResponse());
    }
}
