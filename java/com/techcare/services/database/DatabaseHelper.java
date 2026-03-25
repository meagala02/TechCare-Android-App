package com.techcare.services.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.techcare.services.models.Booking;
import com.techcare.services.models.Device;
import com.techcare.services.models.Service;
import com.techcare.services.models.User;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "techcare.db";
    private static final int DATABASE_VERSION = 1;

    // Table Names
    private static final String TABLE_USERS = "users";
    private static final String TABLE_DEVICES = "devices";
    private static final String TABLE_SERVICES = "services";
    private static final String TABLE_BOOKINGS = "bookings";

    // Common Columns
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_CREATED_AT = "created_at";

    // Users Table Columns
    private static final String COLUMN_USER_NAME = "name";
    private static final String COLUMN_USER_EMAIL = "email";
    private static final String COLUMN_USER_PHONE = "phone";
    private static final String COLUMN_USER_PASSWORD = "password";
    private static final String COLUMN_USER_PROFILE_IMAGE = "profile_image";
    private static final String COLUMN_USER_MEMBER_SINCE = "member_since";
    private static final String COLUMN_USER_IS_PREMIUM = "is_premium";

    // Devices Table Columns
    private static final String COLUMN_DEVICE_USER_ID = "user_id";
    private static final String COLUMN_DEVICE_NAME = "device_name";
    private static final String COLUMN_DEVICE_TYPE = "device_type";
    private static final String COLUMN_DEVICE_MODEL = "model";
    private static final String COLUMN_DEVICE_SERIAL = "serial_number";
    private static final String COLUMN_DEVICE_IMAGE = "image_url";
    private static final String COLUMN_DEVICE_WARRANTY = "warranty_status";
    private static final String COLUMN_DEVICE_IS_ACTIVE = "is_active";

    // Services Table Columns
    private static final String COLUMN_SERVICE_CATEGORY = "category";
    private static final String COLUMN_SERVICE_NAME = "service_name";
    private static final String COLUMN_SERVICE_DESC = "description";
    private static final String COLUMN_SERVICE_ICON = "icon";
    private static final String COLUMN_SERVICE_IS_ACTIVE = "is_active";

    // Bookings Table Columns
    private static final String COLUMN_BOOKING_USER_ID = "user_id";
    private static final String COLUMN_BOOKING_DEVICE_ID = "device_id";
    private static final String COLUMN_BOOKING_SERVICE_ID = "service_id";
    private static final String COLUMN_BOOKING_NUMBER = "booking_number";
    private static final String COLUMN_BOOKING_ISSUE_DESC = "issue_description";
    private static final String COLUMN_BOOKING_ISSUE_PHOTO = "issue_photo";
    private static final String COLUMN_BOOKING_SERVICE_METHOD = "service_method";
    private static final String COLUMN_BOOKING_STATUS = "status";
    private static final String COLUMN_BOOKING_DATE = "booking_date";
    private static final String COLUMN_BOOKING_EST_COMPLETION = "estimated_completion";
    private static final String COLUMN_BOOKING_TECHNICIAN = "technician_assigned";
    private static final String COLUMN_BOOKING_COST = "cost";
    private static final String COLUMN_BOOKING_UPDATED_AT = "updated_at";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create Users Table
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_USER_NAME + " TEXT,"
                + COLUMN_USER_EMAIL + " TEXT UNIQUE,"
                + COLUMN_USER_PHONE + " TEXT,"
                + COLUMN_USER_PASSWORD + " TEXT,"
                + COLUMN_USER_PROFILE_IMAGE + " TEXT,"
                + COLUMN_USER_MEMBER_SINCE + " TEXT,"
                + COLUMN_USER_IS_PREMIUM + " INTEGER DEFAULT 0,"
                + COLUMN_CREATED_AT + " TEXT"
                + ")";
        db.execSQL(CREATE_USERS_TABLE);

        // Create Devices Table
        String CREATE_DEVICES_TABLE = "CREATE TABLE " + TABLE_DEVICES + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_DEVICE_USER_ID + " INTEGER,"
                + COLUMN_DEVICE_NAME + " TEXT,"
                + COLUMN_DEVICE_TYPE + " TEXT,"
                + COLUMN_DEVICE_MODEL + " TEXT,"
                + COLUMN_DEVICE_SERIAL + " TEXT,"
                + COLUMN_DEVICE_IMAGE + " TEXT,"
                + COLUMN_DEVICE_WARRANTY + " TEXT,"
                + COLUMN_DEVICE_IS_ACTIVE + " INTEGER DEFAULT 1,"
                + COLUMN_CREATED_AT + " TEXT,"
                + "FOREIGN KEY(" + COLUMN_DEVICE_USER_ID + ") REFERENCES "
                + TABLE_USERS + "(" + COLUMN_ID + ")"
                + ")";
        db.execSQL(CREATE_DEVICES_TABLE);

        // Create Services Table
        String CREATE_SERVICES_TABLE = "CREATE TABLE " + TABLE_SERVICES + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_SERVICE_CATEGORY + " TEXT,"
                + COLUMN_SERVICE_NAME + " TEXT,"
                + COLUMN_SERVICE_DESC + " TEXT,"
                + COLUMN_SERVICE_ICON + " TEXT,"
                + COLUMN_SERVICE_IS_ACTIVE + " INTEGER DEFAULT 1"
                + ")";
        db.execSQL(CREATE_SERVICES_TABLE);

        // Create Bookings Table
        String CREATE_BOOKINGS_TABLE = "CREATE TABLE " + TABLE_BOOKINGS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_BOOKING_USER_ID + " INTEGER,"
                + COLUMN_BOOKING_DEVICE_ID + " INTEGER,"
                + COLUMN_BOOKING_SERVICE_ID + " INTEGER,"
                + COLUMN_BOOKING_NUMBER + " TEXT UNIQUE,"
                + COLUMN_BOOKING_ISSUE_DESC + " TEXT,"
                + COLUMN_BOOKING_ISSUE_PHOTO + " TEXT,"
                + COLUMN_BOOKING_SERVICE_METHOD + " TEXT,"
                + COLUMN_BOOKING_STATUS + " TEXT,"
                + COLUMN_BOOKING_DATE + " TEXT,"
                + COLUMN_BOOKING_EST_COMPLETION + " TEXT,"
                + COLUMN_BOOKING_TECHNICIAN + " TEXT,"
                + COLUMN_BOOKING_COST + " REAL,"
                + COLUMN_CREATED_AT + " TEXT,"
                + COLUMN_BOOKING_UPDATED_AT + " TEXT,"
                + "FOREIGN KEY(" + COLUMN_BOOKING_USER_ID + ") REFERENCES "
                + TABLE_USERS + "(" + COLUMN_ID + "),"
                + "FOREIGN KEY(" + COLUMN_BOOKING_DEVICE_ID + ") REFERENCES "
                + TABLE_DEVICES + "(" + COLUMN_ID + "),"
                + "FOREIGN KEY(" + COLUMN_BOOKING_SERVICE_ID + ") REFERENCES "
                + TABLE_SERVICES + "(" + COLUMN_ID + ")"
                + ")";
        db.execSQL(CREATE_BOOKINGS_TABLE);

        // Seed initial data
        seedData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKINGS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DEVICES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERVICES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // User CRUD Operations
    public long addUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_NAME, user.getName());
        values.put(COLUMN_USER_EMAIL, user.getEmail());
        values.put(COLUMN_USER_PHONE, user.getPhone());
        values.put(COLUMN_USER_PASSWORD, user.getPassword());
        values.put(COLUMN_USER_PROFILE_IMAGE, user.getProfileImage());
        values.put(COLUMN_USER_MEMBER_SINCE, user.getMemberSince());
        values.put(COLUMN_USER_IS_PREMIUM, user.isPremium() ? 1 : 0);
        values.put(COLUMN_CREATED_AT, getCurrentDateTime());

        long id = db.insert(TABLE_USERS, null, values);
        db.close();
        return id;
    }

    public User getUserByEmailOrPhone(String emailOrPhone) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_USERS + " WHERE "
                + COLUMN_USER_EMAIL + " = ? OR " + COLUMN_USER_PHONE + " = ?";
        Cursor cursor = db.rawQuery(query, new String[] { emailOrPhone, emailOrPhone });

        User user = null;
        if (cursor.moveToFirst()) {
            user = new User();
            user.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            user.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_NAME)));
            user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_EMAIL)));
            user.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_PHONE)));
            user.setPassword(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_PASSWORD)));
            user.setProfileImage(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_PROFILE_IMAGE)));
            user.setMemberSince(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_MEMBER_SINCE)));
            user.setPremium(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USER_IS_PREMIUM)) == 1);
            user.setCreatedAt(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CREATED_AT)));
        }
        cursor.close();
        db.close();
        return user;
    }

    public User getUserById(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, COLUMN_ID + "=?",
                new String[] { String.valueOf(userId) }, null, null, null);

        User user = null;
        if (cursor.moveToFirst()) {
            user = new User();
            user.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            user.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_NAME)));
            user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_EMAIL)));
            user.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_PHONE)));
            user.setPassword(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_PASSWORD)));
            user.setProfileImage(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_PROFILE_IMAGE)));
            user.setMemberSince(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_MEMBER_SINCE)));
            user.setPremium(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USER_IS_PREMIUM)) == 1);
            user.setCreatedAt(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CREATED_AT)));
        }
        cursor.close();
        db.close();
        return user;
    }

    // Service CRUD Operations
    public List<Service> getAllServices() {
        List<Service> services = new ArrayList<>();
        String query = "SELECT * FROM " + TABLE_SERVICES + " WHERE "
                + COLUMN_SERVICE_IS_ACTIVE + " = 1";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                Service service = new Service();
                service.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                service.setCategory(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_CATEGORY)));
                service.setServiceName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_NAME)));
                service.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_DESC)));
                service.setIcon(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_ICON)));
                service.setActive(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_IS_ACTIVE)) == 1);
                services.add(service);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return services;
    }

    public List<Service> getServicesByCategory(String category) {
        List<Service> services = new ArrayList<>();
        String query = "SELECT * FROM " + TABLE_SERVICES + " WHERE "
                + COLUMN_SERVICE_CATEGORY + " = ? AND " + COLUMN_SERVICE_IS_ACTIVE + " = 1";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, new String[] { category });

        if (cursor.moveToFirst()) {
            do {
                Service service = new Service();
                service.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                service.setCategory(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_CATEGORY)));
                service.setServiceName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_NAME)));
                service.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_DESC)));
                service.setIcon(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_ICON)));
                service.setActive(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_IS_ACTIVE)) == 1);
                services.add(service);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return services;
    }

    // Device CRUD Operations
    public long addDevice(Device device) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_DEVICE_USER_ID, device.getUserId());
        values.put(COLUMN_DEVICE_NAME, device.getDeviceName());
        values.put(COLUMN_DEVICE_TYPE, device.getDeviceType());
        values.put(COLUMN_DEVICE_MODEL, device.getModel());
        values.put(COLUMN_DEVICE_SERIAL, device.getSerialNumber());
        values.put(COLUMN_DEVICE_IMAGE, device.getImageUrl());
        values.put(COLUMN_DEVICE_WARRANTY, device.getWarrantyStatus());
        values.put(COLUMN_DEVICE_IS_ACTIVE, device.isActive() ? 1 : 0);
        values.put(COLUMN_CREATED_AT, getCurrentDateTime());

        long id = db.insert(TABLE_DEVICES, null, values);
        db.close();
        return id;
    }

    public List<Device> getUserDevices(int userId) {
        List<Device> devices = new ArrayList<>();
        String query = "SELECT * FROM " + TABLE_DEVICES + " WHERE "
                + COLUMN_DEVICE_USER_ID + " = ?";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, new String[] { String.valueOf(userId) });

        if (cursor.moveToFirst()) {
            do {
                Device device = new Device();
                device.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                device.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DEVICE_USER_ID)));
                device.setDeviceName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DEVICE_NAME)));
                device.setDeviceType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DEVICE_TYPE)));
                device.setModel(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DEVICE_MODEL)));
                device.setSerialNumber(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DEVICE_SERIAL)));
                device.setImageUrl(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DEVICE_IMAGE)));
                device.setWarrantyStatus(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DEVICE_WARRANTY)));
                device.setActive(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DEVICE_IS_ACTIVE)) == 1);
                device.setCreatedAt(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CREATED_AT)));
                devices.add(device);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return devices;
    }

    // Booking CRUD Operations
    public long addBooking(Booking booking) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_BOOKING_USER_ID, booking.getUserId());
        values.put(COLUMN_BOOKING_DEVICE_ID, booking.getDeviceId());
        values.put(COLUMN_BOOKING_SERVICE_ID, booking.getServiceId());
        values.put(COLUMN_BOOKING_NUMBER, generateBookingNumber());
        values.put(COLUMN_BOOKING_ISSUE_DESC, booking.getIssueDescription());
        values.put(COLUMN_BOOKING_ISSUE_PHOTO, booking.getIssuePhoto());
        values.put(COLUMN_BOOKING_SERVICE_METHOD, booking.getServiceMethod());
        values.put(COLUMN_BOOKING_STATUS, booking.getStatus());
        values.put(COLUMN_BOOKING_DATE, booking.getBookingDate());
        values.put(COLUMN_BOOKING_EST_COMPLETION, booking.getEstimatedCompletion());
        values.put(COLUMN_BOOKING_TECHNICIAN, booking.getTechnicianAssigned());
        values.put(COLUMN_BOOKING_COST, booking.getCost());
        values.put(COLUMN_CREATED_AT, getCurrentDateTime());
        values.put(COLUMN_BOOKING_UPDATED_AT, getCurrentDateTime());

        long id = db.insert(TABLE_BOOKINGS, null, values);
        db.close();
        return id;
    }

    public List<Booking> getUserBookings(int userId) {
        List<Booking> bookings = new ArrayList<>();
        String query = "SELECT b.*, d." + COLUMN_DEVICE_NAME + ", s." + COLUMN_SERVICE_NAME
                + " FROM " + TABLE_BOOKINGS + " b"
                + " LEFT JOIN " + TABLE_DEVICES + " d ON b." + COLUMN_BOOKING_DEVICE_ID
                + " = d." + COLUMN_ID
                + " LEFT JOIN " + TABLE_SERVICES + " s ON b." + COLUMN_BOOKING_SERVICE_ID
                + " = s." + COLUMN_ID
                + " WHERE b." + COLUMN_BOOKING_USER_ID + " = ?"
                + " ORDER BY b." + COLUMN_CREATED_AT + " DESC";

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(query, new String[] { String.valueOf(userId) });

        if (cursor.moveToFirst()) {
            do {
                Booking booking = new Booking();
                booking.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                booking.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_USER_ID)));
                booking.setDeviceId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_DEVICE_ID)));
                booking.setServiceId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_SERVICE_ID)));
                booking.setBookingNumber(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_NUMBER)));
                booking.setIssueDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_ISSUE_DESC)));
                booking.setIssuePhoto(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_ISSUE_PHOTO)));
                booking.setServiceMethod(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_SERVICE_METHOD)));
                booking.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_STATUS)));
                booking.setBookingDate(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_DATE)));
                booking.setEstimatedCompletion(
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_EST_COMPLETION)));
                booking.setTechnicianAssigned(
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_TECHNICIAN)));
                booking.setCost(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_COST)));
                booking.setCreatedAt(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CREATED_AT)));
                booking.setUpdatedAt(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_UPDATED_AT)));

                // Set device and service names
                booking.setDeviceName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DEVICE_NAME)));
                booking.setServiceName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_NAME)));

                bookings.add(booking);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return bookings;
    }

    public List<Booking> getCurrentBookings(int userId) {
        List<Booking> bookings = new ArrayList<>();
        List<Booking> allBookings = getUserBookings(userId);
        for (Booking booking : allBookings) {
            if (!booking.getStatus().equalsIgnoreCase("completed")) {
                bookings.add(booking);
            }
        }
        return bookings;
    }

    public List<Booking> getBookingHistory(int userId) {
        List<Booking> bookings = new ArrayList<>();
        List<Booking> allBookings = getUserBookings(userId);
        for (Booking booking : allBookings) {
            if (booking.getStatus().equalsIgnoreCase("completed")) {
                bookings.add(booking);
            }
        }
        return bookings;
    }

    // Helper Methods
    private String getCurrentDateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        return sdf.format(new Date());
    }

    private String generateBookingNumber() {
        Random random = new Random();
        int number = 9000 + random.nextInt(1000);
        return "TC-" + number;
    }

    // Seed Data for Demo
    private void seedData(SQLiteDatabase db) {
        // Seed Services
        String[] categories = { "Mobile", "Computer", "Home", "Wearables" };
        String[][] serviceData = {
                { "Mobile", "Smartphones", "Screen, Battery, Water damage", "smartphone" },
                { "Computer", "Laptops & Computers", "OS, Hardware, Virus removal", "laptop_mac" },
                { "Home", "Home Appliances", "Fridge, AC, Washing Machine", "kitchen" },
                { "Wearables", "Smartwatch Repair", "Smartwatch repair & diagnostics", "watch" },
                { "Mobile", "Consoles", "Playstation, Xbox, Nintendo", "sports_esports" }
        };

        for (String[] service : serviceData) {
            ContentValues values = new ContentValues();
            values.put(COLUMN_SERVICE_CATEGORY, service[0]);
            values.put(COLUMN_SERVICE_NAME, service[1]);
            values.put(COLUMN_SERVICE_DESC, service[2]);
            values.put(COLUMN_SERVICE_ICON, service[3]);
            values.put(COLUMN_SERVICE_IS_ACTIVE, 1);
            db.insert(TABLE_SERVICES, null, values);
        }
    }
}
