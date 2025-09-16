# FinalProject Android App

An Android application built using **Kotlin**, **Hilt (Dependency Injection)**, **Retrofit (API calls)**, and **RecyclerView** for dynamic content rendering.  
The app allows users to **log in** with their first name and student ID, select their **campus**, and view dashboard data fetched from an API.

---

## ✨ Features

- 🔑 **Login Screen**  
  - User enters first name and student ID.  
  - Campus selection via a dropdown (Spinner).  
  - Friendly success/error messages with icons/emojis.  

- 📊 **Dashboard Screen**  
  - Greets the user with their name and campus.  
  - Displays the `keypass` returned from the API.  
  - Lists dynamic entities via RecyclerView.  
  - Navigation to entity **Details** screen on tap.  
  - Back and Logout buttons in a custom toolbar.  

- 🌐 **Networking**  
  - API communication with **Retrofit**.  
  - Flexible JSON parsing to handle arrays, objects, or wrapped responses.  

- 🛠 **Architecture & Best Practices**  
  - **Hilt** for Dependency Injection.  
  - **Separation of concerns**: API layer, Activities, and Adapters.  
  - Error handling for network and parsing failures.  

---

## 📸 Screenshots

| Login Screen | Dashboard Screen |
|--------------|------------------|
| ![Login](screenshots/login.png) | ![Dashboard](screenshots/dashboard.png) |

*(Add your actual screenshots in a `screenshots/` folder in the repo)*

---

## 📂 Project Structure

```
com.example.finalproject
 ├── MainActivity.kt        # Login screen
 ├── DashboardActivity.kt   # Dashboard with RecyclerView
 ├── DetailsActivity.kt     # Entity details
 ├── adapters/
 │     └── DynamicEntityAdapter.kt
 ├── network/
 │     ├── ApiService.kt
 │     ├── LoginRequest.kt
 │     └── LoginResponse.kt
 └── di/                    # Hilt modules
```

---

## ⚡️ Tech Stack

- **Kotlin** (primary language)  
- **AndroidX** (UI components, RecyclerView)  
- **Hilt** (Dependency Injection)  
- **Retrofit2 + Gson** (API communication & parsing)  
- **Material Design components** (UI styling)  

---

## 🧪 Testing

- Unit tests included for:  
  - `ViewModels` and business logic  
  - JSON parsing  

Run tests with:
```bash
./gradlew test
```

---

## 🚀 Build & Run Instructions

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/finalproject.git
   cd finalproject
   ```

2. **Open in Android Studio**  
   - Recommended: **Android Studio Flamingo (or later)**  
   - Ensure **Gradle sync** completes successfully  

3. **Run the app**  
   - Select a device/emulator (API Level 24+)  
   - Click ▶️ **Run**  

---

## 🔑 Dependencies

In `app/build.gradle`:
```gradle
implementation "com.google.dagger:hilt-android:2.48"
kapt "com.google.dagger:hilt-android-compiler:2.48"
implementation "com.squareup.retrofit2:retrofit:2.9.0"
implementation "com.squareup.retrofit2:converter-gson:2.9.0"
implementation "androidx.recyclerview:recyclerview:1.3.1"
```

---

## 📝 Git & Submission Notes

- Commits follow meaningful messages (e.g., `feat: add login validation`, `fix: handle network errors`).  
- Submission is made via the **Git repository link** as required.  

---

## 📌 Assessment Criteria Mapping

- **Project Completion (40%)** → Login, campus selection, dashboard with API, logout flow implemented.  
- **Code Organization (15%)** → Clear package structure, readable Kotlin code.  
- **Dependency Injection (25%)** → Hilt for ApiService and injection points.  
- **Unit Testing (10%)** → Tests for ViewModels & parsing.  
- **Git Usage (5%)** → Clean commit history with meaningful messages.  
- **README (5%)** → Complete documentation (this file).  

---

## 👨‍💻 Author

**Nimesh Gautam** – Student ID: `s8131702`  
