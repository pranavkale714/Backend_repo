package com.example.backend.controller;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/data")
public class DataController {

    @GetMapping
    public Map<String, String> getData() {
        String result = ""; // safe initialization instead of null
        Map<String, String> response = new HashMap<>();

        if(result != null && !result.isEmpty()) {
            response.put("message", "Data fetched");
            return response;
        }
        response.put("message", "No data");
        return response;
    }
}
