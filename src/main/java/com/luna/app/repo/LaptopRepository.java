package com.luna.app.repo;

import org.springframework.stereotype.Repository;

@Repository
public class LaptopRepository {
    public void save() {
        System.out.println("Saved to DB!");
    }
}
