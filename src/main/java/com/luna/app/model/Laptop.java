package com.luna.app.model;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer {
    public Laptop() {
        System.out.println("Laptop object created..");
    }
    public void run() {
        System.out.println("Running on laptop..");
    }
}
