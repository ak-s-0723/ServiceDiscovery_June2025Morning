package org.example.servicediscovery_june2025morning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServiceDiscoveryJune2025MorningApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceDiscoveryJune2025MorningApplication.class, args);
    }

}
