# TechCare Android App

A native Android application for TechCare Services - repair and servicing for electronic devices and home appliances.

## Features

- 🔐 User Authentication (Local SQLite)
- 📱 Service Browsing (Mobile, Laptop, Home Appliances)
- 📝 Service Request Booking
- 📊 Booking Management & Tracking
- 👤 Profile Management
- 💾 Local SQLite Database

## Tech Stack

- **Language**: Java
- **UI**: XML Layouts with Material Design
- **Database**: SQLite
- **Architecture**: Traditional Android (Activities + Fragments)

## Project Structure

```
app/src/main/java/com/techcare/services/
├── activities/      # All Activity classes
├── fragments/       # Fragment classes for bottom navigation
├── adapters/        # RecyclerView adapters
├── models/          # Data models (User, Device, Service, Booking)
├── database/        # DatabaseHelper for SQLite operations
└── utils/           # Utility classes

app/src/main/res/
├── layout/          # XML layout files
├── values/          # colors.xml, strings.xml, themes.xml, dimens.xml
├── drawable/        # Images and drawable resources
└── menu/            # Menu XML files
```

## Setup Instructions

1. **Prerequisites**
   - Android Studio (Arctic Fox or later)
   - JDK 8 or higher
   - Android SDK (API 24+)

2. **Open Project**
   ```bash
   # Clone/Download the project
   cd TechCareAndroid
   
   # Open in Android Studio
   # File -> Open -> Select TechCareAndroid folder
   ```

3. **Build & Run**
   - Let Gradle sync complete
   - Connect Android device or start emulator
   - Click Run button or press Shift+F10

## Database Schema

### Users Table
- id, name, email, phone, password, profile_image, member_since, is_premium, created_at

### Devices Table
- id, user_id, device_name, device_type, model, serial_number, image_url, warranty_status, is_active, created_at

### Services Table  
- id, category, service_name, description, icon, is_active

### Bookings Table
- id, user_id, device_id, service_id, booking_number, issue_description, issue_photo, service_method, status, booking_date, estimated_completion, technician_assigned, cost, created_at, updated_at

## Screens

1. **Splash Screen** - App entry with branding
2. **Welcome** - Hero image with features
3. **Login/Register** - User authentication
4. **Home Dashboard** - Quick booking & active bookings
5. **Service Browsing** - Browse repair services
6. **Service Request** - Submit repair request
7. **My Bookings** - View booking history
8. **Profile** - User profile & devices
9. **Support & FAQ** - Help center

## Color Scheme

- **Primary**: #135BEC (Blue)
- **Background Light**: #F6F6F8
- **Background Dark**: #101622
- **Surface Dark**: #1C1F27

## Testing

### Test User for Demo
- Email: `alex@techcare.com`
- Phone: `555-0100`
- Password: `demo123`

(Demo user will be created automatically on first database initialization)

## Build APK

```bash
# Debug APK
./gradlew assembleDebug

# Release APK
./gradlew assembleRelease
```

Output: `app/build/outputs/apk/`

## Minimum Requirements

- Android 7.0 (API 24) or higher
- 50 MB free storage

## Author

TechCare Development Team

## License

Proprietary - TechCare Services © 2024
