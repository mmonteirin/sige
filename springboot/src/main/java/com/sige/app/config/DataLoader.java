package com.sige.app.config;

import com.sige.app.service.SigeService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner initData(SigeService sigeService) {
        return args -> sigeService.seedData();
    }
}
