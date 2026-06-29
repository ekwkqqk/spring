package com.example.eai.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

@ConfigurationProperties(prefix = "eai")
public class EaiProperties {

    private String systemCode = "EAI001";
    private List<String> allowedSenderSystems = new ArrayList<>();

    public String getSystemCode() {
        return systemCode;
    }

    public void setSystemCode(String systemCode) {
        this.systemCode = systemCode;
    }

    public List<String> getAllowedSenderSystems() {
        return allowedSenderSystems;
    }

    public void setAllowedSenderSystems(List<String> allowedSenderSystems) {
        this.allowedSenderSystems = allowedSenderSystems;
    }
}
