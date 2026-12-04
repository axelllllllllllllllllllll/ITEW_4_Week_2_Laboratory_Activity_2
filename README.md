## Laboratory Activity: Team Code Collaboration with Git & GitHub in Android Studio (Kotlin)

## Team Members and Roles

| Member | Role | Feature (CRUD) | Branch | Files |
|--------|------|----------------|--------|-------|
| REMOJO, AXEL  T. | Team Leader / Repo Maintainer | Project setup, database, docs | `feature/setup-docs` | Gradle files, `MainActivity.kt`, `StudentViewModel.kt`, `data/*`, `README.md` |
| SEGUNDO, JEWEL  P. | Developer | Create: add student screen | `feature/create` | `AddStudentScreen.kt`, `Validation.kt` |
| RUSTRIA, JAMELLE CASANDRA  A. | Developer | Read: student list + search | `feature/read` | `StudentListScreen.kt` |
| RIÑON, ROJANNE AIZACH  A. | Developer | Update: edit student screen | `feature/update` | `EditStudentScreen.kt` |
| RIÑON, ROJANNE AIZACH  A. | Developer / UI | Delete + app theme | `feature/delete` | `DeleteConfirmDialog.kt`, `Color.kt`, `Theme.kt` |


## How to Clone and Run

1. Install [Android Studio](https://developer.android.com/studio) (latest stable) and Git.
2. Clone the repository:
   ```
   git clone https://github.com/<your-username>/student-records-android.git
   ```
   Or in Android Studio: File > New > Project from Version Control > GitHub.
3. Click **Trust Project**, then wait for Gradle sync to finish.
4. Create an emulator (Device Manager) or connect a phone with USB debugging on.
5. Click **Run**. The app starts with 5 sample students.
