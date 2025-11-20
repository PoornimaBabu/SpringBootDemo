package com.luna.app.model;

import org.springframework.stereotype.Component;

@Component
public class CPU {
    public CPU() {
        System.out.println("Object CPU is created!");
    }
    public void run() {
        System.out.println("Running..");
    }
}
