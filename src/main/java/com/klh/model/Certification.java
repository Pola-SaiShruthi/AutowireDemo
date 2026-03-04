package com.klh.model;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 101;
    private String name = "Spring Boot";
    private String dateOfCompletion = "02-March-2026";

    public String toString() {
        return "Certification ID: " + id +
                ", Name: " + name +
                ", Completed On: " + dateOfCompletion;
    }
}