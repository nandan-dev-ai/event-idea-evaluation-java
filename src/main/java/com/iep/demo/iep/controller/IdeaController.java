package com.iep.demo.iep.controller;

import org.springframework.stereotype.Component;

@Component
public class IdeaController {

    public String getIdea() {
        System.out.println("called");
        return "idea";
    }
}
