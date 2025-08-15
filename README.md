# Project Structure
This project is structured to separate the backend (Java) and frontend (HTML, CSS, JavaScript)
## Backend (Java)
The backend is responsible for handling the business logic, data persistence, and interactions with external services. It is organized into several packages:

- dao: Data Access Objects, responsible for interacting with the database. Used with the forms
- database: accesses data from the database using daos. all classes in use it except the forms
- mailServer: Handles email-related functionalities.
- model: Contains the data models used throughout the application.
- routes: Defines the REST API routes.It also handles HTTP requests depending on the annotation and path
- utils: Utility classes for common functionalities.

##### NB: The PDF Generator is not linked properly, it creates and adds the signature, we do have proof of it being created within the project, but not with the front-end. (directory is "resources" from earnit5/resources and files are skata_with_image_and_filled_...)
##### You can log in as Staff with the following credentials: mail: staff@gmail.com ; password:staff
## Frontend (WebApp)
The frontend consists of static files (HTML, CSS, JavaScript) that provide the user interface and handle user interactions.


- html: HTML files defining the structure of the web pages.
- css: CSS files for styling the HTML pages.
- js: JavaScript files for adding interactivity to the web pages.
- images: Contains images used in the web application.


## Installation and Configuration
- Step 1: Install and Configure JDK 17
Download JDK 17: Download the appropriate JDK 17 version from the Oracle website.

Install JDK 17: Follow the installation instructions provided.

Set Environment Variables:

JAVA_HOME: Set this to the JDK installation directory.
PATH: Add the bin directory of the JDK to the PATH.



- Step 2: Install Tomcat 10.1
Download Tomcat 10.1: Download the latest stable version from the Tomcat website.

Extract Tomcat: Extract the downloaded ZIP file to a suitable directory (e.g., C:\Development\apache-tomcat-10.1.8).

Start Tomcat:

For Windows, run startup.bat located in the bin directory.
For Linux/MacOS, run startup.sh.
Access Tomcat at http://localhost:8080.

- Step 3: Connect Tomcat to IntelliJ
Configure Tomcat in IntelliJ:
Go to File > Settings > Build, Execution, Deployment > Application Servers.
Click the + icon and select Tomcat Server.
Set the Tomcat Home to your Tomcat installation directory.
- Step 4: Create a Maven Web Application Project in IntelliJ
Create a Maven Project:
In IntelliJ, select New Project.
Choose Maven and proceed with the default settings.
Import the Project:
Select Import Project from Existing Sources.
Navigate to your project directory and select it.
- Step 5: Test-Based Design in Maven
Add JUnit Dependency:

Go to Maven Repository and find the latest JUnit version.
Add the dependency to your pom.xml.

- Step 6: Deploy the Web Application
Deploy with IntelliJ:

Go to Run > Edit Configurations.
Add a new configuration for Tomcat Server.
Select your project’s WAR file in the Deployment tab.
Run the configuration to deploy the application.

## Authors and contributors 
- Shyam Naguine
  - s2735709
- Samu Suhendi
  - s3146499
- Mochamet Dimitrios Elsamani
  - s3209334
- Darius Luca
  - s3131777
- Adomas Pulsys 
  - s3209105

## Mentor
- Yuliya Alyoshyna