# KinetiX - Transform Your Movement

<div align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/app_logo.webp" alt="KinetiX Logo" width="200"/>
  <h3>Your AI-Powered Fitness Companion</h3>
</div>

## 📱 About KinetiX

KinetiX is a comprehensive Android fitness application that combines AI-powered posture analysis, personalized workout planning, and nutrition management to help users achieve their fitness goals. Built with modern Android development practices, the app leverages machine learning and computer vision to provide real-time exercise form feedback.

### 🎯 Project Purpose

The app aims to democratize fitness by providing:
- **AI-powered posture correction** for safe and effective workouts
- **Personalized workout recommendations** based on user profiles and goals
- **Comprehensive nutrition planning** with dietary preferences
- **Progress tracking** and streak management
- **Accessible fitness guidance** for users of all levels

## ✨ Key Features

### 🤖 AI-Powered Posture Analysis
- **Real-time pose detection** using ML Kit and MediaPipe
- **Exercise form feedback** for multiple exercise types:
  - Strength training: Squats, Bench Press, Deadlift, Shoulder Press, Bicep Curls, Tricep Extensions
  - Yoga poses: Warrior Pose, Tree Pose, Downward Dog, Cobra Pose, Chair Pose
  - General fitness: Plank, Posture analysis
- **Rep counting** with form validation
- **Visual feedback** with pose overlays

### 💪 Personalized Workout Planning
- **Smart workout recommendations** based on:
  - Fitness level (Beginner, Intermediate, Advanced)
  - Goals (Weight Loss, Muscle Gain, General Fitness)
  - Location (Home, Gym, Yoga)
  - Available days per week
- **Exercise variety** with different difficulty levels
- **Progress tracking** and completion status
- **Workout streak management**

### 🥗 Nutrition Management
- **Personalized meal plans** based on:
  - Dietary preferences (Vegetarian, Vegan, Non-Vegetarian, Keto)
  - Nutritional goals
  - Activity levels
  - Allergies and preferences
- **Macro tracking** (Protein, Carbs, Fats)
- **Calorie management** with BMR calculations
- **Meal timing** and portion recommendations

### 📊 Progress Tracking
- **Step counting** with activity recognition
- **Workout completion** tracking
- **Streak management** for motivation
- **Progress visualization**

### 🔐 User Management
- **Firebase Authentication** with Google Sign-in
- **User profile management**
- **Data synchronization** across devices
- **Privacy-focused** design

## 🛠 Tech Stack

### Core Technologies
- **Language**: Kotlin
- **Platform**: Android (API 28+)
- **Architecture**: MVVM with ViewBinding
- **UI Framework**: Material Design 3

### AI & Computer Vision
- **ML Kit**: Pose detection and analysis
- **MediaPipe**: Advanced pose estimation
- **CameraX**: Camera integration
- **Custom pose analysis** algorithms

### Backend & Data
- **Firebase Authentication**: User management
- **Firestore**: Real-time database
- **Google Play Services**: Location and activity

### Libraries & Dependencies
- **AndroidX**: Core Android components
- **Material Components**: UI components
- **Glide**: Image loading and caching
- **Lottie**: Animations
- **Navigation Component**: Fragment management

## 🚀 Installation & Setup

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK API 28+
- Google Play Services
- Firebase project setup

### Setup Instructions

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/KinetiX.git
   cd KinetiX
   ```

2. **Configure Firebase**
   - Create a Firebase project
   - Download `google-services.json` and place it in the `app/` directory
   - Enable Authentication and Firestore in Firebase Console

3. **Configure Google Play Services**
   - Add your Google Play Services configuration
   - Update the default web client ID in `strings.xml`

4. **Build and Run**
   ```bash
   ./gradlew build
   ./gradlew installDebug
   ```

### Development Setup

1. **Open in Android Studio**
   - Import the project
   - Sync Gradle files
   - Install required SDK components

2. **Configure Permissions**
   - Camera permissions for pose detection
   - Activity recognition for step counting
   - Internet access for Firebase

3. **Run on Device**
   - Connect Android device or use emulator
   - Enable developer options and USB debugging
   - Install and run the app

## 🤝 Contributing

### Welcome Contributors!

Thank you for choosing to contribute to KinetiX as part of GirlScript Summer of Code (GSSoC'25)!

### Communication & Support

To make communication easier and help you with doubts, issue discussions, announcements, and progress tracking, we've created an official WhatsApp group for contributors.

**📱 Join our WhatsApp Group:**
[KinetiX Contributors Group](https://chat.whatsapp.com/Jcu9SCdoccw1nIoHhDJep2?mode=ac_t)

### Guidelines for Contributors

Please:
- **Introduce yourself** after joining the WhatsApp group
- **Ask doubts freely** and stay respectful
- **Check pinned messages** in the group regularly
- **Follow the contribution guidelines** below

### Contribution Process

1. **Fork the repository**
2. **Create a feature branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```
3. **Make your changes**
4. **Test thoroughly**
5. **Commit with clear messages**
   ```bash
   git commit -m "feat: add new exercise type"
   ```
6. **Push to your fork**
7. **Create a Pull Request**

### Code Style Guidelines

- Follow Kotlin coding conventions
- Use meaningful variable and function names
- Add comments for complex logic
- Write unit tests for new features
- Follow Material Design principles for UI

### Areas for Contribution

- **New Exercise Types**: Add support for more exercises
- **UI/UX Improvements**: Enhance user interface
- **Performance Optimization**: Improve app performance
- **Bug Fixes**: Report and fix issues
- **Documentation**: Improve code documentation
- **Testing**: Add unit and integration tests

## 📁 Project Structure

```
app/src/main/java/com/asdevs/kinematix/
├── database/           # Firebase repositories
├── dietPlanner/        # Nutrition planning
├── fragments/          # UI fragments
├── models/             # Data models
├── postureCorrection/  # AI pose analysis
├── progress/           # Progress tracking
├── workoutPlanner/     # Workout management
├── workoutStreak/      # Streak tracking
└── ui/theme/          # UI theming
```

## 🔧 Configuration

### Firebase Setup
1. Create a new Firebase project
2. Add Android app with package name: `com.asdevs.kinematix`
3. Download `google-services.json`
4. Enable Authentication and Firestore

### Google Play Services
- Configure Google Sign-in
- Set up Activity Recognition
- Configure location services (if needed)

## 📱 Permissions

The app requires the following permissions:
- **Camera**: For pose detection and analysis
- **Activity Recognition**: For step counting
- **Internet**: For Firebase connectivity
- **Storage**: For saving user data

## 📄 License

MIT License

Copyright (c) 2025 Akshat Sharma

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.

## 📞 Contact & Support

- **Project Maintainer**: Akshat Sharma
- **WhatsApp Group**: [Join here](https://chat.whatsapp.com/Jcu9SCdoccw1nIoHhDJep2?mode=ac_t)
- **Issues**: Use GitHub Issues for bug reports and feature requests

---

<div align="center">
  <p><strong>Happy Coding! 💻</strong></p>
  <p><em>— Maintainer Team, KinetiX</em></p>
</div> 