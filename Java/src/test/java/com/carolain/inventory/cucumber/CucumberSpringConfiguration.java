package com.carolain.inventory.cucumber;

import com.carolain.inventory.service.NotificationService; // Importa tu interfaz
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@CucumberContextConfiguration
@SpringBootTest
public class CucumberSpringConfiguration {

    // 1. Create mock here
    @MockBean
    private NotificationService notificationService;
}