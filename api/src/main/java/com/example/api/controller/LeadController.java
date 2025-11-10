package com.example.api.controller;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.Collections;

@RestController
@RequestMapping("/leads")
@ConditionalOnProperty(name = "com.example.api.LeadController.disabled", havingValue = "false", matchIfMissing = true)
public class LeadController {

    @GetMapping(path = {"", "/"}, produces = "application/json")
    public Map<String, String> root() {
        return Collections.singletonMap("message", "hello leads");
    }

}
