package com.gauravnarula.miniquotationdiscoveryservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class MiniQuotationDiscoveryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MiniQuotationDiscoveryServiceApplication.class, args);
    }

}
