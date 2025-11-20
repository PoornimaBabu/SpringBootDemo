package com.luna.app;

import com.luna.app.config.AppConfig;
//import com.luna.app.model.Alien;
import com.luna.app.model.Laptop;
import com.luna.app.service.LaptopService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
//import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class SpringBootDemoApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(SpringBootDemoApplication.class, args);
        Laptop lp = context.getBean(Laptop.class);
        LaptopService laptopService = context.getBean(LaptopService.class);
        laptopService.addLap(lp);



//        Programmer prg = context.getBean(Programmer.class);
//        Code c = context.getBean(Code.class);
//        prg.show();
//        c.work();
//        Working with Java based config
//        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//        CPU cp = context.getBean(CPU.class);
//        cp.run();
//        Code c = context.getBean(Code.class);
//        c.work();
//        Computer comp = context.getBean(Computer.class);
//        comp.run();
//        Alien a = context.getBean(Alien.class);
//        a.test();
//        System.out.println(a.getAge());
	}

}
