package com.luminar.bloomdirect;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class BloomDirectApplication extends SpringBootServletInitializer {
    public static void main(String[] args) {
        SpringApplication.run(BloomDirectApplication.class, args);
    }
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(BloomDirectApplication.class);
    }
}
