package com.github.cdprete.gh4488;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.cloud.netflix.eureka.server.EurekaProperties;
import org.springframework.context.annotation.Bean;

/**
 * @author tk35c
 * since 01/04/2026
 **/
@EnableEurekaServer
@SpringBootApplication
public class EurekaServer {
    private static final int DATACENTER_START_INDEX = 2;
    private static final int DATACENTER_END_INDEX = 4;

    public static void main(String[] args) {
        SpringApplication.run(EurekaServer.class, args);
    }

    @Bean
    @ConfigurationProperties("eureka")
    EurekaProperties eurekaProperties(@Value("${NODE_NAME:#{null}}") String nodeName) {
        final EurekaProperties properties = new EurekaProperties();
        if(nodeName != null && nodeName.length() >= DATACENTER_END_INDEX) {
            properties.setDatacenter(nodeName.substring(DATACENTER_START_INDEX, DATACENTER_END_INDEX));
        }

        return properties;
    }
}
