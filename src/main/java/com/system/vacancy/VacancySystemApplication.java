package com.system.vacancy;

import com.system.vacancy.externalSources.hhClient.util.HhConfigurationProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@EnableConfigurationProperties(HhConfigurationProperties.class)
@SpringBootApplication
public class VacancySystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(VacancySystemApplication.class, args);
    }

}
