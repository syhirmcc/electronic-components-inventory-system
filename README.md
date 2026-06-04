# Vacation Scheduler

## Purpose of the Application

Vacation Scheduler is an Android mobile application designed to help users plan and organize their vacations and associated excursions. The application allows users to create detailed vacation itineraries including hotel accommodations, travel dates, and specific activities or excursions planned during each vacation. Users can set alerts to be notified about upcoming vacations and excursions, and share their vacation details with friends and family via email, SMS, or other sharing methods.

The application uses Room Framework for persistent data storage, ensuring all vacation and excursion information is saved locally on the device and persists between app sessions.

---

## Application Features and Usage Instructions

### Getting Started
1. **Launch the application** - The home screen displays a welcome message and a "View Vacations" button
2. **Click "View Vacations"** to access the main vacation management screen

### Managing Vacations

#### Creating a New Vacation (Rubric: B1a, B2, B3b)
1. From the Vacation List screen, tap the **+ (plus) button** in the bottom right corner
2. Enter the following information:
    - **Vacation Title** (e.g., "Beach Getaway")
    - **Hotel** name or accommodation
    - **Start Date** in MM/dd/yy format (e.g., 06/15/25)
    - **End Date** in MM/dd/yy format (e.g., 06/22/25)
3. Tap the **three-dot menu** in the top right
4. Select **"Save Vacation"**

#### Viewing Vacation Details (Rubric: B3a, B3g, C)
1. From the Vacation List, **tap on any vacation** to view its details
2. The detail screen displays:
    - All vacation information (title, hotel, dates)
    - A list of associated excursions below the vacation fields

#### Editing a Vacation (Rubric: B3b)
1. Open the vacation details by tapping on a vacation
2. Modify any field (title, hotel, dates)
3. Tap the **three-dot menu** → **"Save Vacation"**

#### Deleting a Vacation (Rubric: B1b, B3b)
1. Open the vacation details
2. Tap the **three-dot menu** → **"Delete Vacation"**
3. **Note:** The application prevents deletion if excursions are associated with the vacation

#### Date Validation (Rubric: B3c, B3d)
- All dates must be entered in **MM/dd/yy format** (two-digit month, day, and year)
- The application validates that the **end date is after the start date**
- Invalid dates will display an error message and prevent saving

### Managing Excursions

#### Creating a New Excursion (Rubric: B3h, B4, B5b)
1. Open a vacation's details
2. Tap the **+ (plus) button** in the bottom right corner
3. Enter the following information:
    - **Excursion Title** (e.g., "Snorkeling", "Hiking")
    - **Date** in MM/dd/yy format
4. Tap the **three-dot menu** → **"Save Excursion"**

#### Viewing Excursion Details (Rubric: B5a, C)
1. From the Vacation Details screen, scroll to the excursion list
2. **Tap on any excursion** to view its details

#### Editing an Excursion (Rubric: B5b)
1. Open the excursion details by tapping on it
2. Modify the title or date
3. Tap the **three-dot menu** → **"Save Excursion"**

#### Deleting an Excursion (Rubric: B5b)
1. Open the excursion details
2. Tap the **three-dot menu** → **"Delete Excursion"**

#### Excursion Date Validation (Rubric: B5c, B5e)
- Excursion dates must be in **MM/dd/yy format**
- The application validates that the **excursion date falls within the vacation's date range**
- Invalid dates will display an error message and prevent saving

### Setting Alerts and Notifications

#### Vacation Alerts (Rubric: B3e)
1. Open a vacation's details
2. Tap the **three-dot menu**
3. Select **"Set Start Alert"** to receive a notification on the vacation start date
4. Select **"Set End Alert"** to receive a notification on the vacation end date
5. Notifications will display the vacation title and indicate whether it is starting or ending

#### Excursion Alerts (Rubric: B5d)
1. Open an excursion's details
2. Tap the **three-dot menu** → **"Set Excursion Alert"**
3. A notification will display on the excursion date with the excursion title

### Sharing Vacation Details (Rubric: B3f)
1. Open a vacation's details
2. Tap the **three-dot menu** → **"Share Vacation"**
3. The application displays all vacation information including:
    - Vacation title, hotel, start date, and end date
    - All associated excursions with their titles and dates
4. Choose your preferred sharing method:
    - Email (Gmail)
    - SMS (Messages)
    - Copy to clipboard
    - Save to Drive
    - Other installed sharing applications

### Adding Sample Data
For testing purposes, the application includes a sample data feature:
1. From the Vacation List, tap the **three-dot menu** → **"Add Sample Vacations"**
2. From any Vacation Details screen, tap the **three-dot menu** → **"Add Sample Excursions"**

---

## Android Version Compatibility

The signed APK is deployed for:
- **Minimum SDK:** API 26 (Android 8.0 Oreo)
- **Target SDK:** API 34 (Android 14)
- **Compatible with:** Android 8.0 (Oreo) and higher

The application will run on any Android device running Android 8.0 or later versions.

---

## Technical Features Used

The application utilizes the following Android features and technologies:

### Data Persistence (Rubric: B1)
- **Room Framework** - SQLite database abstraction for storing vacations and excursions
- **Entity classes** - Vacation and Excursion entities with primary keys and foreign key relationships
- **DAO (Data Access Objects)** - Database operations for CRUD functionality
- **Repository Pattern** - Centralized data management with background thread execution

### User Interface
- **Activities** - MainActivity, VacationList, VacationDetails, ExcursionDetails
- **RecyclerView** - Efficient list display for vacations and excursions
- **Adapters** - VacationAdapter and ExcursionAdapter for binding data to views
- **FloatingActionButton** - Quick access to create new items
- **EditText** - User input for vacation and excursion details
- **Menu** - Options menus for save, delete, alert, and share actions

### Notifications (Rubric: B3e, B5d)
- **AlarmManager** - Scheduling notifications for future dates
- **BroadcastReceiver** - Receiving and displaying scheduled alerts
- **NotificationManager** - Creating and displaying notifications
- **NotificationChannel** - Required for Android 8.0+ notification handling

### Sharing (Rubric: B3f)
- **Intent.ACTION_SEND** - Android's sharing framework
- **Intent Chooser** - Allowing users to select their preferred sharing method

### Date and Time
- **SimpleDateFormat** - Parsing and validating date strings in MM/dd/yy format
- **Date validation** - Custom validation logic for date ranges and relationships

---

## GitLab Repository

The complete source code for this project is available at:

**https://gitlab.com/wgu-gitlab-environment/student-repos/smccle18/d308-mobile-application-development-android.git**

### Repository Contents
- Complete Android Studio project
- All Java source files (Activities, Entities, DAOs, Database classes)
- Layout XML files for all screens
- Menu resource files
- Signed APK file (app-release.apk)
- Git commit history demonstrating incremental development

---

## Project Structure
```
d308-mobile-application-development-android/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/vacationscheduler/
│   │       │   ├── UI/
│   │       │   │   ├── MainActivity.java
│   │       │   │   ├── VacationList.java
│   │       │   │   ├── VacationDetails.java
│   │       │   │   ├── ExcursionDetails.java
│   │       │   │   ├── VacationAdapter.java
│   │       │   │   ├── ExcursionAdapter.java
│   │       │   │   └── MyReceiver.java
│   │       │   ├── entities/
│   │       │   │   ├── Vacation.java
│   │       │   │   └── Excursion.java
│   │       │   ├── dao/
│   │       │   │   ├── VacationDAO.java
│   │       │   │   └── ExcursionDAO.java
│   │       │   └── database/
│   │       │       ├── VacationDatabaseBuilder.java
│   │       │       └── Repository.java
│   │       └── res/
│   │           ├── layout/
│   │           │   ├── activity_main.xml
│   │           │   ├── activity_vacation_list.xml
│   │           │   ├── activity_vacation_details.xml
│   │           │   ├── activity_excursion_details.xml
│   │           │   ├── vacation_list_item.xml
│   │           │   └── excursion_list_item.xml
│   │           └── menu/
│   │               ├── menu_vacation_list.xml
│   │               ├── menu_vacation_details.xml
│   │               └── menu_excursion_details.xml
│   └── release/
│       └── app-release.apk
├── README.md
└── STORYBOARD_VISUAL.pdf
```

---

## Installation Instructions

### Installing the APK
1. Transfer the **app-release.apk** file to an Android device
2. Enable **"Install from Unknown Sources"** in device settings (if required)
3. Open the APK file and tap **"Install"**
4. Once installed, open the **Vacation Scheduler** app

### Running from Source
1. Clone the repository from GitLab
2. Open the project in **Android Studio**
3. Sync Gradle files
4. Run the application on an emulator or connected Android device (API 26+)

---

## Author

**Student:** smccle18  
**Course:** D308 - Mobile Application Development - Android  
**Institution:** Western Governors University

---

## License

This project is submitted as coursework for Western Governors University and is for educational purposes only.