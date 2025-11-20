package com.luna.app.service;

import com.luna.app.repo.LaptopRepository;
import com.luna.app.model.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {
    @Autowired
    private LaptopRepository laprepo;

    public void addLap(Laptop lap) {
        laprepo.save();
    }
}
