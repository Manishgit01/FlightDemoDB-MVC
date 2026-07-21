package com.example.FlightDemoDB.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FlightController {

    @GetMapping("/")
    public String home() {

        return "index";

    }

}