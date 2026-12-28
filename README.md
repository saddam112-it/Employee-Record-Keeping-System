# Employee Record Keeping System – Consolidated Update

## Requirements
- Java 17 or later
- Maven
- MySQL 8.0 or later
- Internet connection on first Maven build (to download Apache POI and Maven dependencies)

## Before running
1. Back up your current project and MySQL database.
2. Open `src/main/java/com/ers/DB.java`.
3. Set the local MySQL password in `PASSWORD`, or configure the `ERS_DB_PASSWORD` environment variable.
4. Keep the database name `employee_records`.
5. Do not drop or recreate the existing database.

The application creates the `employment_periods` table automatically and adds a safe history record for existing archived employees where possible. Existing employee records and admin accounts are retained.

## Run
Open a terminal in the folder containing `pom.xml`, then run:

```bash
mvn clean compile exec:java
```

If Maven cannot find `pom.xml`, the terminal is in the wrong folder. Open the inner project folder that directly contains `pom.xml`.

## Default administrator
If the `admins` table is empty, the application creates:
- Username: `admin`
- Password: `admin123`

If an admin account already exists, it is preserved. Use the existing credentials.

## Features
- Updated admin login screen.
- Dashboard cards, gender and employment-status pie charts, and department chart.
- Unified searchable employee tables for View All, Former, Archive and Update.
- Employee profile with photograph and complete stored details.
- Compulsory photograph for adding/updating employees.
- Automatic read-only joining date for new employees.
- Archive with admin password verification and actual leaving date.
- Rejoin from the former employee profile; the current joining date becomes the rejoin date, while completed employment periods are preserved in `employment_periods`.
- Excel `.xlsx` export of the currently displayed employee list (including any search filter).
- Existing duplicate prevention, 10-digit contact validation, department-based IDs and salary increment projections.

## Notes
- Photos are stored under the project's `employee_photos` folder. Keep this folder when moving or backing up the project.
- Excel export uses Apache POI, which Maven downloads automatically on first build.
- Java source was checked for Java 17 compilation. Live MySQL behaviour and Excel file creation still need to be tested on the target computer.
