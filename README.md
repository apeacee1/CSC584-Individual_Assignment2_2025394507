# CSC584 Individual Assignment 2 -- Profile Management System

**Student Name:** Mohamad Hafizuddin Bin Hussein\
**Student ID:** 2025394507\
**Course:** CSC584

## 1. Project Description

The Profile Management System is an upgraded version of the Personal
Profile Web Application developed for CSC584 Individual Assignment 1.
The system allows users to submit, store, view, search, update, delete,
and filter student profile information.

The application uses an HTML form to collect student information. A Java
Servlet processes the submitted information, a JavaBean stores the
profile data, and JDBC connects the application to an Apache Derby
database. JSP pages are used to display the submitted profile and manage
the stored records.

The system follows the Model-View-Controller (MVC) approach: -
**Model:** `ProfileBean.java` and `ProfileDAO.java` - **View:** JSP
pages - **Controller:** Java Servlet classes

## 2. Technologies Used

- **HTML** -- Student profile input form
- **CSS** -- Page layout, colours, background image, buttons, and
  responsive styling
- **JavaScript** -- Live character counter, input trimming, form
  validation, and submission confirmation
- **Java Servlet** -- Receives form submissions and handles profile
  management requests
- **JavaBean** -- Stores student profile information using private
  attributes and getter/setter methods
- **JDBC** -- Connects the application to the database and performs
  SQL operations
- **JSP (JavaServer Pages)** -- Displays profile information and
  profile management pages
- **Apache Derby (Java DB)** -- Stores student profile records
- **Java Web (Apache Ant)** -- NetBeans project type and build system
- **GlassFish Server 4.1.1** -- Application server used for
  development
- **Apache NetBeans IDE** -- Development environment
- **JDK 8** -- Java development kit used for the project

## 3. Application Features

- Collects **Name, Student ID, Programme, Email, Hobbies, and About
  Me** information through an HTML form.
- Saves submitted student profile information into the `PROFILE` table
  in the `StudentProfilesDB` database.
- Displays the submitted profile information on `Profile.jsp`.
- Displays all stored student records through the **View All
  Profiles** page.
- Provides **Search Profile** to search for a student using Student ID
  or Name.
- Provides **Edit Profile** to update the stored student information.
  Student ID is used to identify the record and is not editable.
- Provides **Delete Profile** with a confirmation message before
  deleting a record.
- Provides **Filter Profiles** by Programme or Hobbies.
- Displays a live **0--300 character counter** for the About Me field.
- Trims extra spaces, checks required fields, and asks for
  confirmation before submitting the profile.
- Uses a university-themed background, profile icon, and consistent
  page styling.

## 4. Project Structure

The `Profile Management System` project contains the following files and
folders:

- **build.xml** -- Build configuration file for the NetBeans project.
- **nbproject/** -- Contains NetBeans project configuration files.
- **src/**
  - **java/**
    - **com/profile/**
      - **ProfileBean.java** -- JavaBean that stores student
        profile information and provides getter and setter
        methods.
      - **ProfileDAO.java** -- Handles the Derby database
        connection and SQL operations, including insert,
        retrieve, search, update, delete, and filter.
      - **ProfileServlet.java** -- Receives the profile form
        submission, creates a `ProfileBean`, saves the profile,
        and forwards the result to `Profile.jsp`.
      - **ViewProfilesServlet.java** -- Retrieves all profile
        records and forwards them to `viewProfiles.jsp`.
      - **SearchProfileServlet.java** -- Searches profile
        records using Student ID or Name.
      - **EditProfileServlet.java** -- Retrieves a selected
        profile using Student ID and forwards it to
        `editProfile.jsp`.
      - **UpdateProfileServlet.java** -- Receives edited profile
        information and updates the database record.
      - **DeleteProfileServlet.java** -- Deletes a selected
        profile record.
      - **FilterProfileServlet.java** -- Filters profile records
        by Programme or Hobbies.
      - **TestConnectionServlet.java** -- Used to test the
        database connection during development.
- **web/**
  - **index.html** -- Displays the student profile input form.
  - **Profile.jsp** -- Displays the profile information after it has
    been saved successfully.
  - **viewProfiles.jsp** -- Displays all profile records and
    provides Search, Filter, Edit, and Delete controls.
  - **editProfile.jsp** -- Displays the selected profile information
    in an editable form.
  - **css/**
    - **style.css** -- Controls the appearance and layout of the
      application.
  - **Images/**
    - **fskm.png** -- University-themed background image.
    - **Profile Icon.png** -- Profile icon used in the interface.
  - **WEB-INF/**
    - **web.xml** -- Configures the welcome page and the
      `ProfileServlet` URL mapping.
- **screenshots/** -- Contains screenshots of the project structure,
  database, and application pages.

## 5. Project Structure Screenshot

The screenshot below shows the Profile Management System project
structure in Apache NetBeans.

![Profile Management System Project
Structure](screenshots/project-structure.png)

## 6. Database Configuration

The application uses **Apache Derby (Java DB)**.

- **Database Name:** `StudentProfilesDB`
- **Table Name:** `PROFILE`
- **Database URL:** `jdbc:derby://localhost:1527/StudentProfilesDB`
- **Database User:** `app`
- **Database Password:** `app`

The `PROFILE` table stores the following fields:

Field Data Type Description

---

`STUDENTID` `VARCHAR(20)` Student ID and primary key
`NAME` `VARCHAR(100)` Student name
`PROGRAMME` `VARCHAR(100)` Student programme
`EMAIL` `VARCHAR(100)` Student email address
`HOBBIES` `VARCHAR(255)` Student hobbies
`INTRODUCTION` `VARCHAR(500)` Student introduction

The database connection settings are defined in `ProfileDAO.java`. If a
different Derby database name, username, password, or port is used,
update the connection settings in that file to match the local database
configuration.

## 7. Software Requirements

- Apache NetBeans IDE with Java Web support
- JDK 8
- GlassFish Server 4.1.1 configured in NetBeans
- Apache Derby (Java DB) with the Network Server running
- A web browser such as Google Chrome or Microsoft Edge

## 8. How to Run the Application

1.  Download or clone this repository.
2.  Extract the project folder if it is downloaded as a ZIP file.
3.  Open **Apache NetBeans IDE**.
4.  Select **File → Open Project** and choose the
    `Profile Management System` folder (the folder containing
    `build.xml` and `nbproject`).
5.  Ensure JDK 8 and **GlassFish Server 4.1.1** are installed and
    configured in NetBeans.
6.  Start the Apache Derby Network Server from the NetBeans **Services**
    tab under **Databases → Java DB**.
7.  Create the `StudentProfilesDB` database and the `PROFILE` table
    using the database configuration and SQL statement in Section 6. If
    the database and table have already been created, this step can be
    skipped.
8.  Check the database URL and login settings in `ProfileDAO.java`. Make
    sure they match the local Derby database.
9.  Right-click the `Profile Management System` project and select
    **Clean and Build**.
10. Right-click the project and select **Run** to deploy the application
    to GlassFish.
11. Fill in the student profile form and click **Submit Profile**.
12. After the profile is saved, use **View All Profiles** to open the
    profile management page.
13. Use Search, Filter, Edit, or Delete to manage the stored student
    profile records.

## 9. Application Flow

HTML Form
→ Servlet
→ JavaBean
→ JDBC
→ Apache Derby Database
→ JSP Output

## 10. Screenshots

The screenshots below show the main pages and features of the Profile
Management System. Save the screenshots in the `screenshots` folder
using the filenames shown in the image paths.

### Project Structure

![Project Structure](screenshots/project-structure.png)

### Student Profile Form

![Student Profile Form](screenshots/profile-form.png)

### Saved Profile Output

![Saved Profile Output](screenshots/profile-output.png)

### View All Profiles

![View All Profiles](screenshots/view-all-profiles.png)

### Search Profile

![Search Profile](screenshots/search-profile.png)

### Edit Profile Process

![Edit Profile](screenshots/edit-process.png)

### Edit Profile

![Edit Profile](screenshots/edit-profile.png)

### Delete Profile Process (Ahmad Ali)

![Delete Profile](screenshots/delete-process.png)

### Delete Profile

![Delete Profile](screenshots/delete-profile.png)

### Filter Profiles (Programme)

![Filter Profiles](screenshots/filter-profiles-programme.png)

### Filter Profiles (Hobbies)

![Filter Profiles](screenshots/filter-profiles-hobbies.png)

### Database Table

![Database Table](screenshots/database-table.png)
