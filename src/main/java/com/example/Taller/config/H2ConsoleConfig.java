
package com.example.Taller.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class H2ConsoleConfig {
     @Bean
     public org.springframework.boot.web.servlet.ServletRegistrationBean<org.h2.server.web.JakartaWebServlet> h2servletRegistration() {
          var registration = new org.springframework.boot.web.servlet.ServletRegistrationBean<>(
            new org.h2.server.web.JakartaWebServlet()
        );
        registration.addUrlMappings("/h2-console/*");
        return registration;
     
     
     }
}
