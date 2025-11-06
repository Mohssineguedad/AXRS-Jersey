package com.example.config;

import com.example.rest.CompteRestJaxRSAPI;
import org.glassfish.jersey.server.ResourceConfig;
import jakarta.ws.rs.ApplicationPath;
import org.springframework.stereotype.Component;

@Component
@ApplicationPath("/api")  // <- Tous tes endpoints REST seront sous /api
public class MyConfig extends ResourceConfig {
    public MyConfig() {
        register(CompteRestJaxRSAPI.class);
    }
}
