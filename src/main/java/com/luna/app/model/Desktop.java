package com.luna.app.model;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Desktop implements Computer {
    public Desktop() {
        System.out.println("Desktop object created..");
    }

    public void run() {
        System.out.println("Running on desktop..");
    }
}
