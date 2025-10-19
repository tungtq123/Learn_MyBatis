package com.gfg.springlearnmybatis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude =  SecurityAutoConfiguration.class)
public class SpringLearnMyBatisApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringLearnMyBatisApplication.class, args);
    }

}
