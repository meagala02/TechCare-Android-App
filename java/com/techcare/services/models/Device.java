package com.techcare.services.models;

public class Device {
    private int id;
    private int userId;
    private String deviceName;
    private String deviceType; // smartphone, laptop, appliance, etc.
    private String model;
    private String serialNumber;
    private String imageUrl;
    private String warrantyStatus;
    private boolean isActive;
    private String createdAt;

    // Constructors
    public Device() {
    }

    public Device(int id, int userId, String deviceName, String deviceType, String model,
            String serialNumber, String imageUrl, String warrantyStatus,
            boolean isActive, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.deviceName = deviceName;
        this.deviceType = deviceType;
        this.model = model;
        this.serialNumber = serialNumber;
        this.imageUrl = imageUrl;
        this.warrantyStatus = warrantyStatus;
        this.isActive = isActive;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getWarrantyStatus() {
        return warrantyStatus;
    }

    public void setWarrantyStatus(String warrantyStatus) {
        this.warrantyStatus = warrantyStatus;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
