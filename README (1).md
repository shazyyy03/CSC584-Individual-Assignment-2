NUR SHAZWANA BINTI SAI'MAN 

2025382603 

CDCS2404A

# CSC584 Individual Assignment 2

## Student Profile Management System

This project is a database-based Student Profile Management System
developed using Java Servlet, JSP, JDBC, HTML and CSS.

## Features

* Add a new student profile
* Display the submitted profile
* View all student profiles
* Search by Student ID, name or programme
* Edit an existing profile
* Delete a profile
* Store profile information in Apache Derby

## Technologies Used

* Java
* Java Servlet
* JavaServer Pages (JSP)
* JDBC
* HTML5
* CSS3
* Apache Derby / Java DB
* GlassFish Server 4.1.1
* NetBeans IDE

## Database

Database name:

StudentProfilesDB

Database username:

app

Database password:

app

The database creation script is available in:

database.sql

## Database Table

The PROFILE table contains:

* STUDENTID
* NAME
* PROGRAMME
* EMAIL
* HOBBIES
* BIO

## Application Functions

### Add Profile

Users can enter student information through the profile form.
The information is processed by ProfileServlet and stored in
StudentProfilesDB.

### View Profiles

viewProfiles.jsp retrieves and displays all student records from
the PROFILE table.

### Search Profiles

Users can search using Student ID, name or programme.

### Edit Profile

Users can select Edit, update the profile information and save
the changes to the database.

### Delete Profile

Users can delete a selected profile after confirming the action.

## How to Run

1. Open the project in NetBeans IDE.
2. Configure GlassFish Server 4.1.1.
3. Start Java DB.
4. Create the StudentProfilesDB database.
5. Use username `app` and password `app`.
6. Run the SQL commands inside `database.sql`.
7. Clean and build the project.
8. Deploy the project to GlassFish.
9. Run the application.
10. Open the application using the generated localhost URL.

## Application Flow

HTML Form
→ Servlet
→ JavaBean
→ JDBC
→ Apache Derby Database
→ JSP Output

# OUTPUT

\## Screenshots2



\### Personal Profile Form



!\[Personal Profile Form](screenshots2/01-profile-form.png)



\### Submitted Personal Profile



!\[Submitted Personal Profile](screenshots2/02-profile-submitted.png)



\### View All Profiles



!\[View All Profiles](screenshots2/03-view-all-profiles.png)



\### Search Profiles



!\[Search Profiles](screenshots2/04-search-profiles.png)



\### Edit Profile Form



!\[Edit Profile Form](screenshots2/05-edit-profile-form.png)



\### Updated Profile



!\[Updated Profile](screenshots2/06-profile-updated.png)



\### Delete Confirmation



!\[Delete Confirmation](screenshots2/07-delete-confirmation.png)



\### Profile Deleted



!\[Profile Deleted](screenshots2/08-profile-deleted.png)



\### Database Table



!\[Database Table](screenshots2/09-database-table.png)



\### Project Structure



!\[Project Structure](screenshots2/10-project-structure.png)

