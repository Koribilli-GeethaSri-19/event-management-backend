package com.example.EventManagement.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.EventManagement.repository.EventRepository;
import com.example.EventManagement.repository.UserRepository;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public Map<String, Long> getDashboardData() {

        Map<String, Long> data = new HashMap<>();

        data.put("totalEvents", eventRepository.count());
        data.put("totalUsers", userRepository.count());

        return data;
    }
}