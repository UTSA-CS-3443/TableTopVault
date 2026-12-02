## **TableTop Vault - Group 6**

JavaFX board game inventory, patron directory, and rental management application built using the Model-View-Controller pattern.

## Features
- Public Game Catalog and Staff Login: View shelf availability upon startup and log in as staff (1234 / 1234).
- The Shelf (Game CRUD): List, search, add, update, and delete board games with immediate persistence to data/games.csv.
- Customer Management (Patron CRUD): Register, search, update, and remove customer profiles persisted in data/customers.csv.
- Checkout and Check-In Counter: Record board game checkouts and returns, automatically updating shelf availability and data/rentals.csv.

## Contributors
- Sylvia Krystal Meza
- Jarrod Kamal Heath
- Michael Gonzalez
- Obada Y Musa

## Architecture & UML Diagram
The application follows the Model-View-Controller (MVC) design pattern with flat-file CSV persistence in `data/`.

![TableTop Vault MVC UML Diagram](TableTopVault_UML.png)

## System Requirements
- **Java Development Kit (JDK) 26**
- **JavaFX 21.0.6**
- **ControlsFX 11.2.1**
- Apache Maven (or the included `./mvnw` Maven Wrapper)
- IntelliJ IDEA (recommended)
- Internet access for the initial download of Maven dependencies (runs offline afterward)
- Required CSV data files included in the repository (`data/games.csv`, `data/customers.csv`, `data/rentals.csv`, `data/staff.csv`)
- Maven manages the application's dependencies through the `pom.xml` file.

## Running the Application
### Method 1: Run Directly Through IntelliJ (Recommended)
1. Locate and open `TableTopVaultApplication.java`.
2. Click the green Run button in IntelliJ.
3. Wait for the application to launch.
4. Log in using valid staff credentials (StaffName: `1234`, Password: `1234`).

### Method 2: Run Through Maven (IntelliJ Tool Window)
1. Navigate to View → Tool Windows → Maven.
2. Expand the `TableTopVault` project.
3. Expand Plugins.
4. Expand `javafx`.
5. Double-click `javafx:run`.
6. Log in using valid staff credentials (StaffName: `1234`, Password: `1234`).

### Method 3: Run Through Terminal (Maven Wrapper)

    chmod +x mvnw
    ./mvnw clean javafx:run

## Known Issues
- **CSV Delimiter Handling:** Flat-file loaders split fields on raw commas (`,`). Entering commas inside game notes or customer notes may shift CSV columns when reloaded.
- **Exact-Match Search:** The Find Game and Find Customer screens perform exact (case-insensitive) title and full-name lookups rather than partial-string or phone-number filtering.
- **Pre-Seeded Staff Account:** `data/staff.csv` uses a pre-seeded staff credential (`1234` / `1234`) without an in-app staff registration screen, and `Staff.login()` compares credential columns strictly without trimming whitespace.
- **JDK Target Version:** `pom.xml` targets `<release>26</release>`; running on an older JDK (such as JDK 21) requires either JDK 26 or updating `<release>` in `pom.xml` to match the local JDK.
- **Unused Scaffolding Files:** `customer-screen.fxml`, `game-screen.fxml`, and `styles/theme.css` remain in `layouts/` from early layout prototyping; active screens use inline FXML styling.

## Technologies Used
- Java
- JavaFX
- Scene Builder
- FXML
- CSV
- Git and GitHub

## Repository
The application source code, resources, UML diagram, and required data files are maintained in the team's assigned GitHub repository (`UTSA-CS-3443/TableTopVault`).
