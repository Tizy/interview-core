package com.sas.interview.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api")
public class InterviewController {

    @GetMapping("interview")
    public String testEndPpoint() {
        return new String("This is a test endpoint for interview application, commit successful!");
    }
    
    
}
