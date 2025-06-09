#  Authors
1. Noluthando Mohoni - ST10246312  
2.  Moosa Sibiya - ST10365787 
3. Mokran Ait Amara - ST10303286  

---

# 💸 Budget-E: Smart Expense & Gamified Savings Tracker

**Budget-E** is a beautifully crafted Android application that empowers users to take control of their financial lives. Built using Kotlin and integrating both **Firebase** (for online sync) and **RoomDB** (for offline access), it brings together intuitive budgeting, visual progress tracking, bill reminders, and rewarding mini-games into one seamless mobile experience.

---

## 📱 Final Features

### 🧾 Expense Tracking
- Manually add expenses with name, amount, category, and timestamp.
- Search and filter through a detailed **Transaction History**.
- Attach photos to expenses via camera capture.
- Filter transactions by **custom date range** and **category**.

### 📊 Budget & Goals
- Set **minimum and maximum limits** for each category.
- Real-time feedback if you’re overspending.
- Visual indicators (Green / Yellow / Red) to track compliance.

### 📈 Graphs & Analytics
- Graph of **spending per category** over a selected period.
- Compare actual spend vs. **min/max goals**.
- Visual dashboard of monthly budget performance.

### 🔔 Smart Expense Reminders
- Add bills, set due dates, and receive early reminders.
- Tabs: **To Set**, **Upcoming**, **Paid Bills**.
- Customize frequency, lead time, and receive push alerts.

### 🕹️ Gamified Features
- 🎮 Play **Tic Tac Toe** against a simulated opponent to earn rewards.
- 🎯 Unlock badges, track streaks, and monitor personal progress.

### 👥 Profile Management
- Update personal info and view summary stats.
- Differentiate between Free and Premium tiers.

---

## 🧠 Tech Stack

| Component               | Technology             |
|------------------------|------------------------|
| Language               | Kotlin                 |
| UI Layout              | Android XML            |
| Local DB               | RoomDB                 |
| Cloud DB               | Firebase Realtime DB   |
| Authentication         | Firebase Auth          |
| Charts                 | MPAndroidChart         |
| Navigation             | ConstraintLayout, Bottom Nav, Fragments |
| CI/CD                  | GitHub Actions         |

---

## 📂 Project Structure

bash
Budget-E-MOB-Application/
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com.example.budget_e_mob_app/
│           │       ├── ui/            # Activities & Fragments
│           │       ├── data/          # Room models, DAOs
│           │       └── adapter/       # RecyclerView adapters
│           ├── res/
│           │   ├── layout/            # UI XML layouts
│           │   ├── drawable/          # Icons, Images
│           │   ├── values/            # Strings, colours, styles
│           │   └── menu/              # Bottom nav menu
├── assets/
│   └── images/                         # App icon, UI mockups, navigation diagrams
│       ├── app_icon.png
│       ├── splash_screen_demo.png
│       ├── dashboard_overview.png
│       ├── reminder_tabs_example.png
│       └── spending_graph_sample.png

###  Getting Started
Follow these steps to get Budget-E up and running on your machine:
🔁 Clone the Repository
bash
CopyEdit
git clone https://github.com/your-username/budget-e.git
🧰 Open and Configure the Project
1.	Open the project in Android Studio.
2.	Connect Firebase:
o	Add your google-services.json file to the /app directory.
o	Enable Firebase Authentication and Firebase Realtime Database in the Firebase Console.
3.	Assets:
o	Add your image resources to res/drawable/ as needed.
Run the App
•	Sync Gradle and run the app on an Android emulator or physical device.

###  Demo Video
 Watch Our App Walkthrough:

###  Assets Folder
This repository includes a dedicated /assets/images/ folder containing:
•	 App icon (PNG and vector format)
•	Splash screen animation preview
•	 Main dashboard interface screenshot
•	Graph visualisation examples
•	Smart Reminder tab view illustrations

You can download the full ZIP of all UI and icon assets used in this project below:
 [Download Asset Pack (ZIP)](https://github.com/VCSTDN2024/prog7313-part3-poe-budget-e/releases/download/v1.0/budget-e-assets.zip)

###  Updated Planning and Design Document 
You can download the full zip of the document below:


###  GitHub Actions
We’ve integrated GitHub Actions for continuous integration:
•	✅ Linting: Automatically checks for syntax and formatting issues on each push.
•	✅ Build Verification: Ensures the app compiles correctly.
•	🔄 Future Integration-Ready: Placeholder for automated testing and deployment.

###  License
This project is licensed under the MIT License.
Please see the LICENSE file in the repository for full terms.

###  Acknowledgments
Special thanks to our lecturers and reviewers for their guidance.
This project was inspired by design and UX best practices from:
•	UX Designs (User Experience)
•	Qapital App’s gamified savings concept

