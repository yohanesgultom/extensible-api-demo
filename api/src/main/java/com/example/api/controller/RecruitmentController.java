package com.example.api.controller;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.Collections;

@RestController
@ConditionalOnProperty(name = "com.example.api.RecruitmentController.disabled", havingValue = "false", matchIfMissing = true)
public class RecruitmentController {

    @GetMapping(path = {"", "/"}, produces = "application/json")
    public Map<String, String> root() {
        return Collections.singletonMap("message", "index");
    }

    @GetMapping(path = "/hello1", produces = "application/json")
    public Map<String, String> hello1() {
        return Collections.singletonMap("message", "hello 1");
    }

    @GetMapping(path = "/hello2", produces = "application/json")
    public Map<String, String> hello2() {
        return Collections.singletonMap("message", "hello 2");
    }
}