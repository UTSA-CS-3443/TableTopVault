## **TableTop Vault - Group 6**

JavaFX board game inventory, patron directory, and rental management application built using the Model-View-Controller pattern.

## Features
- Public Game Catalog and Staff Login: View shelf availability upon startup and log in as staff (1234 / 1234).
- The Shelf (Game CRUD): List, search, add, update, and delete board games with immediate persistence to data/games.csv.
- Customer Management (Patron CRUD): Register, search, update, and remove customer profiles persisted in data/customers.csv.
- Checkout and Check-In Counter: Record board game checkouts and returns, automatically updating shelf availability and data/rentals.csv.

## Contributors
- [Sylvia Meza]
- [Jarrod Kamal Heath]
- [Michael Gonzalez]
- [Obada Y Musa]

## System Requirements
- **Java Development Kit (JDK) 26**
- **JavaFX 21.0.6**
- **ControlsFX 11.2.1**
- Apache Maven
- IntelliJ IDEA (recommended)
- Internet access for the initial download of Maven dependencies
- Required CSV data files included in the repository
- Maven manages the application's dependencies through the pom.xml file.


## Running the Application
### Method 1: Run Directly Through IntelliJ (Recommended)
1. Locate and open TableTopVaultApplication.java.
2. Click the green Run button in IntelliJ.
3. Wait for the application to launch.
4. Log in using valid staff credentials (StaffName: 1234, Password: 1234).

### Method 2: Run Through Maven
1. Navigate to View → Tool Windows → Maven.
2. Expand the TableTopVault project.
3. Expand Plugins.
4. Expand javafx.
5. Double-click javafx:run.
6. Log in using valid staff credentials (StaffName: 1234, Password: 1234).

## Known Issues



## Technologies Used
- Java
- JavaFX
- Scene Builder
- FXML
- CSV
- Git and GitHub

## Repository
The application source code, resources, and required data files are maintained in the team's assigned GitHub repository.
