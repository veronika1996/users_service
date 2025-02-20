package com.user_service.cucumber.glue;

import com.user_service.UserServiceApplication;
import com.user_service.config.GlobalExceptionHandler;
import com.user_service.config.SecurityConfig;
import io.cucumber.spring.CucumberContextConfiguration;
import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@CucumberContextConfiguration
@SpringBootTest(classes = {UserServiceApplication.class, SecurityConfig.class, GlobalExceptionHandler.class}, webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@ActiveProfiles("test")
public class SpringIntegrationTest {

    @Test
    public void test() {
        System.out.println("Running Cucumber tests...");
    }
}
