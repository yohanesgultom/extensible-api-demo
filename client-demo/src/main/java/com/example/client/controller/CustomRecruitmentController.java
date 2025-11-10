package com.example.client.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
public class CustomRecruitmentController {

    // this will override the RecruitmentController's root endpoint
    @GetMapping(path = "/", produces = "application/json")
    public Map<String, String> root() {
        return Collections.singletonMap("message", "hello client");
    }

    @GetMapping(path = "/custom1", produces = "application/json")
    public Map<String, String> custom1() {
        return Collections.singletonMap("message", "hello custom1");
    }
}
