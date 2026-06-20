# Drone Fleet Management App

A comprehensive Android application built with Kotlin to manage and monitor a fleet of drones. This project follows the MVVM architecture and implements modern Android development practices.

## 🚀 Features

### 1. Drone List & Dashboard
- **RecyclerView Implementation**: Displays a list of drones with key information (ID, Name, Battery, Status, Location).
- **Dashboard Statistics**: Real-time summary card showing total drones and counts for each status (Flying, Idle, Charging).
- **Pull-to-Refresh**: Integrated `SwipeRefreshLayout` to refresh drone data manually.

### 2. Search, Filter & Sort
- **Instant Search**: Search drones by **ID**, **Name**, or **Location**. Results update dynamically as you type.
- **Status Filtering**: Filter the fleet by status: *All*, *Flying*, *Idle*, or *Charging*.
- **Battery Sorting**: Sort drones based on battery percentage (*High to Low* or *Low to High*).

### 3. Drone Details
- **Detailed View**: Navigate to a secondary screen to view full telemetry, including:
    - Altitude (m)
    - Speed (km/h)
    - Last Updated Time
- **Parcelable/Serializable Navigation**: Efficient data passing between activities.

### 4. Smart Battery Indicator
Visual representation of battery health:
- 🟢 **Healthy (> 50%)**: Green Progress Bar
- 🟡 **Warning (20% - 50%)**: Yellow Progress Bar
- 🔴 **Critical (< 20%)**: Red Progress Bar

### 5. Robust Error Handling
- **Empty States**: Clear messages for "No Drones Found" (Search) and "No Drones Available" (Empty List).
- **Data Validation**: Toast notifications for invalid or out-of-range data received from the repository.

## 🛠 Tech Stack & Architecture

- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **UI Components**:
    - Material Design 3
    - ViewBinding
    - ConstraintLayout & CardView
    - RecyclerView with `ListAdapter` (DiffUtil)
- **Asynchronous Logic**: Kotlin Coroutines & Flow
- **Data Management**: LiveData & Repository Pattern
- **Theming**: Dark Mode support (DayNight theme)

## 📁 Project Structure

```text
com.example.dronefleetmanagement
├── data/
│   └── model/
│       └── Drone.kt           # Data model (Serializable)
├── repository/
│   └── DroneRepository.kt     # Mock data provider using Flow
├── ui/
│   ├── drone_list/
│   │   ├── DroneListActivity  # Dashboard & List management
│   │   ├── DroneListViewModel # Business logic & State
│   │   └── DroneAdapter       # RecyclerView Adapter
│   └── drone_detail/
│       └── DroneDetailActivity # Telemetry view
└── res/layout/
    ├── activity_drone_list    # Dashboard & Search UI
    ├── activity_drone_detail  # Detail Screen UI
    └── item_drone             # Custom card for RecyclerView
```

## 🛠 Installation & Build

1. Open the project in **Android Studio (Ladybug or newer)**.
2. Perform a **Gradle Sync**.
3. Run the `app` module on an emulator or physical device.
4. To generate the APK: `Build > Build Bundle(s) / APK(s) > Build APK(s)`.

---
**Developed as part of the Android Interview Assignment.**
