package com.ytest;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.ytest.mapper")
public class YTestAiDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(YTestAiDemoApplication.class, args);
    }

}
