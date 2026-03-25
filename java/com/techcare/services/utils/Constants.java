package com.techcare.services.utils;

public class Constants {
    // Intent Extras
    public static final String EXTRA_USER_ID = "user_id";
    public static final String EXTRA_BOOKING_ID = "booking_id";
    public static final String EXTRA_DEVICE_ID = "device_id";
    public static final String EXTRA_SERVICE_ID = "service_id";
    public static final String EXTRA_CATEGORY = "category";

    // Service Methods
    public static final String SERVICE_METHOD_PICKUP = "pickup";
    public static final String SERVICE_METHOD_DROPOFF = "dropoff";

    // Booking Status
    public static final String STATUS_RECEIVED = "received";
    public static final String STATUS_DIAGNOSING = "diagnosing";
    public static final String STATUS_UNDER_REPAIR = "under_repair";
    public static final String STATUS_READY = "ready_for_pickup";
    public static final String STATUS_COMPLETED = "completed";

    // Device Types
    public static final String DEVICE_TYPE_SMARTPHONE = "smartphone";
    public static final String DEVICE_TYPE_LAPTOP = "laptop";
    public static final String DEVICE_TYPE_TABLET = "tablet";
    public static final String DEVICE_TYPE_APPLIANCE = "appliance";

    // Service Categories
    public static final String CATEGORY_MOBILE = "Mobile";
    public static final String CATEGORY_COMPUTER = "Computer";
    public static final String CATEGORY_HOME = "Home";
    public static final String CATEGORY_WEARABLES = "Wearables";

    // Request Codes
    public static final int REQUEST_PICK_IMAGE = 100;
    public static final int REQUEST_CAPTURE_IMAGE = 101;

    // Preferences
    public static final String PREF_DARK_MODE = "dark_mode";
}
