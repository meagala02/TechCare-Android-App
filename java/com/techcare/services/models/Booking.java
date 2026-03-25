package com.techcare.services.models;

import android.graphics.Color;

public class Booking {
    private int id;
    private int userId;
    private int deviceId;
    private int serviceId;
    private String bookingNumber;
    private String issueDescription;
    private String issuePhoto;
    private String serviceMethod; // pickup/dropoff
    private String status; // received, diagnosing, under_repair, ready_for_pickup, completed
    private String bookingDate;
    private String estimatedCompletion;
    private String technicianAssigned;
    private double cost;
    private String createdAt;
    private String updatedAt;

    // Additional fields for display
    private String deviceName;
    private String serviceName;

    // Constructors
    public Booking() {
    }

    public Booking(int id, int userId, int deviceId, int serviceId, String bookingNumber,
            String issueDescription, String issuePhoto, String serviceMethod, String status,
            String bookingDate, String estimatedCompletion, String technicianAssigned,
            double cost, String createdAt, String updatedAt) {
        this.id = id;
        this.userId = userId;
        this.deviceId = deviceId;
        this.serviceId = serviceId;
        this.bookingNumber = bookingNumber;
        this.issueDescription = issueDescription;
        this.issuePhoto = issuePhoto;
        this.serviceMethod = serviceMethod;
        this.status = status;
        this.bookingDate = bookingDate;
        this.estimatedCompletion = estimatedCompletion;
        this.technicianAssigned = technicianAssigned;
        this.cost = cost;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Helper method to get status color
    public int getStatusColor() {
        switch (status.toLowerCase()) {
            case "received":
                return Color.parseColor("#F59E0B"); // Orange
            case "diagnosing":
                return Color.parseColor("#A855F7"); // Purple
            case "under_repair":
                return Color.parseColor("#3B82F6"); // Blue
            case "ready_for_pickup":
                return Color.parseColor("#10B981"); // Green
            case "completed":
                return Color.parseColor("#6B7280"); // Gray
            default:
                return Color.parseColor("#6B7280");
        }
    }

    // Helper method to get status display text
    public String getStatusDisplay() {
        switch (status.toLowerCase()) {
            case "received":
                return "Received";
            case "diagnosing":
                return "Diagnosing";
            case "under_repair":
                return "Under Repair";
            case "ready_for_pickup":
                return "Ready for Pickup";
            case "completed":
                return "Completed";
            default:
                return status;
        }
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

    public int getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public String getBookingNumber() {
        return bookingNumber;
    }

    public void setBookingNumber(String bookingNumber) {
        this.bookingNumber = bookingNumber;
    }

    public String getIssueDescription() {
        return issueDescription;
    }

    public void setIssueDescription(String issueDescription) {
        this.issueDescription = issueDescription;
    }

    public String getIssuePhoto() {
        return issuePhoto;
    }

    public void setIssuePhoto(String issuePhoto) {
        this.issuePhoto = issuePhoto;
    }

    public String getServiceMethod() {
        return serviceMethod;
    }

    public void setServiceMethod(String serviceMethod) {
        this.serviceMethod = serviceMethod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getEstimatedCompletion() {
        return estimatedCompletion;
    }

    public void setEstimatedCompletion(String estimatedCompletion) {
        this.estimatedCompletion = estimatedCompletion;
    }

    public String getTechnicianAssigned() {
        return technicianAssigned;
    }

    public void setTechnicianAssigned(String technicianAssigned) {
        this.technicianAssigned = technicianAssigned;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }
}
