package com.techcare.services.models;

public class Service {
    private int id;
    private String category; // Mobile, Laptop, Home, etc.
    private String serviceName;
    private String description;
    private String icon;
    private boolean isActive;

    // Constructors
    public Service() {
    }

    public Service(int id, String category, String serviceName, String description,
            String icon, boolean isActive) {
        this.id = id;
        this.category = category;
        this.serviceName = serviceName;
        this.description = description;
        this.icon = icon;
        this.isActive = isActive;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
