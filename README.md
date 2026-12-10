# PetCare

**Topic:** Θεμα 5: PetCare - Διαχείριση κτηνιατρικών ραντεβού και ιστορικού κατοικιδίων

**Summary:** PetCare is a comprehensive application designed to help pet owners manage the health and well-being of their pets. It provides features such as appointment scheduling, medication reminders, and health tracking to ensure that pets receive the best care possible.

**Members and Contribution:**
- **it2024005: Γεώργιος Αυγερινόπουλος** - Contribution: Code Development and Backend Implementation, Database Design, README Documentation, Security Implementation
- **it2024058: Φραγκίσκος Μελανίτης** - Contribution: Code Development and Frontend Implementation, README Documentation, User Interface Design, Testing
- **it2024024: Αλέξανδρος Ζαφειρόπουλος** - Contribution: Code Development and API Integration, README Documentation, Testing

## System Architecture & Processes
- **Client/UI:** [Thymeleaf](https://www.thymeleaf.org/) - A modern server-side Java template engine for web and standalone environments.
- **Server/Backend:** Java, spring-boot - A framework that simplifies the development of Java applications, providing a wide range of features for building robust and scalable web applications.
- **Database:** PostgreSQL - process containerized and connected over TCP\JDBC to the backend server.
- **External Blackbox Services:**

## Prerequisites & Environment Variables

### Prerequisites
- **Git** - Version 2.42.0 you can download it from [here](https://git-scm.com/downloads) or use your system's package manager to install it.
- **Java Development Kit (JDK)** - Version 21 you can download it from [here](https://www.oracle.com/java/technologies/javase/jdk21-archive-downloads.html) or use [OpenJDK](https://openjdk.org/) for an open-source alternative.
- Docker, Docker Compose - Version 24 or newer you can download it from [here](https://www.docker.com/products/docker-desktop/) or use your system's package manager to install it.

### Environment Variables
Create a .env file in the project root (or export these variables before running). **Never commit real credentials to Git**.

| **Variable** | **Description** | **What to do** | **Example** |
| :--- | :---| :---| :--- |
| `POSTGRES_USER` | PostgreSQL username | choose your own| your-username|
| `POSTGRES_PASSWORD` | PostgreSQL password | choose your own| your-password|
| `POSTGRES_DB` | PostgreSQL database name | choose your own | petcare_db|
| `POSTGRES_PORT` | PostgreSQL port | any free port| 5432|
| `JWT_SECRET`| Secret key for JWT token generation | generate | see below|

Generate the secret (it must be Base64 of at least 32 bytes, or the app won't start):
```bash
openssl rand -base64 32
```

## Clean Clone and Build instructions
1. Clone the repository:
```bash
git clone https://github.com/avger123/pet-care.git
cd pet-care
```
2. Create a `.env` file in the project root and copy the template, update the placeholder values with your own configuration details before running the project, then set JWT_SECRET in step 3.
```bash
cp .env.example .env
```
3. Generate the JWT secret and paste it to the JWT_SECRET= in .env file:
```bash
openssl rand -base64 32
```
4. Start PostgreSQL using Docker Compose:
```bash
docker compose up -d
```
5. Wait until the database container shows healthy. You can check the status of the containers with:
```bash
docker compose ps
```
6. Run the backend server:
```bash
./mvnw spring-boot:run
```

## How to stop the application
1. Stop the backend server by pressing `Ctrl + C` in the terminal where it is running.
2. Stop the PostgreSQL container using Docker Compose (use -v if you want to drop the volumes to remove the database data):
```bash
docker compose down
```

## Check that the application is running correctly
1. Open your web browser and navigate to `http://localhost:8080/`. You should see the PetCare application homepage.
![PetCare homepage](/docs/images/petcare-homepage.png)
2. You can also check the health of the application by navigating to `http://localhost:8080/actuator/health`. 
   You should see a JSON response indicating that the application is healthy like this:
![Health endpoint returning UP](/docs/images/actuator-healthy.png)
if you see this, it means that the application is running correctly and can connect to the database.
if you don't see this, check the troubleshooting section below to see what might be wrong.
[actuator troubleshooting](#actuator-troubleshooting)

### Actuator Troubleshooting
**if the application has some issues, the actuator will just say that the application is down like this:**
![Health end point returning DOWN when the database is stopped](/docs/images/actuator-down.png)
If you see this, probably the database is not running or the application cannot connect to it. Check your `.env` file and make sure the database is up and running.