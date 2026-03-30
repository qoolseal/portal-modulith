package ru.example.portalmodulith;

import org.springframework.boot.SpringApplication;

public class TestPortalModulithApplication {

    public static void main(String[] args) {
        SpringApplication.from(PortalModulithApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
