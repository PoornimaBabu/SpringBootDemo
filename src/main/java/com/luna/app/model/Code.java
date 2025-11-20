package com.luna.app.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Code {
    @Autowired
    CPU cpu;
    public void work() {
        cpu.run();
    }
}
