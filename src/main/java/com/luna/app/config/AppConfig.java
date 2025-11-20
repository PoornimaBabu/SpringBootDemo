package com.luna.app.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.luna.app")
public class AppConfig {

//    @Bean(name = {"cp", "main"})
//    @Scope("prototype") //By default scope is singleton
//    public CPU cpu(){
//        return new CPU();
//    }
}
