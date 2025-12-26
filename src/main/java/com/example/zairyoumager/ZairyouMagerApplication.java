package com.example.zairyoumager;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
    "com.example.zairyoumager",
    "com.example.zairyoumager.controller",
    "com.example.zairyoumager.entity",
    "com.example.zairyoumager.form",
    "com.example.zairyoumager.mapper",
    "com.example.zairyoumager.service"
})
@MapperScan("com.example.zairyoumager.mapper") // ←★ これを追加！

public class ZairyouMagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ZairyouMagerApplication.class, args);
    }
}

