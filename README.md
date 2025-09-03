# Spring Boot H2 Demo Application for GCP App Engine

This is a Spring Boot application that demonstrates the use of H2 in-memory database with RESTful API controllers, configured for deployment to Google Cloud Platform App Engine.

## Technologies Used

- Java 21
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database
- Spring Validation
- Google Cloud Platform App Engine

## Project Structure

```
spring-boot-h2-demo/
├── src/
│   ├── main/
│   │   ├── appengine/
│   │   │   └── app.yaml
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── demo/
│   │   │               ├── controller/
│   │   │               │   ├── AppEngineController.java
│   │   │               │   └── UserController.java
│   │   │               ├── model/
│   │   │               │   └── User.java
│   │   │               ├── repository/
│   │   │               │   └── UserRepository.java
│   │   │               ├── service/
│   │   │               │   └── UserService.java
│   │   │               └── DemoApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-prod.properties
│   │       └── data.sql
└── pom.xml
```

## Getting Started

### Prerequisites

- Java 21 or higher
- Maven
- Google Cloud SDK

### Running the Application Locally

1. Clone the repository
2. Navigate to the project directory
3. Run the application using Maven:

```bash
mvn spring-boot:run
```

The application will start on port 8080.

## H2 Console (Local Development Only)

You can access the H2 database console at: http://localhost:8080/h2-console

Connection details:
- JDBC URL: jdbc:h2:mem:testdb
- Username: sa
- Password: password

## Deploying to Google Cloud App Engine

1. Make sure you have the Google Cloud SDK installed and configured
2. Authenticate with Google Cloud:

```bash
gcloud auth login
```

3. Set your GCP project:

```bash
gcloud config set project YOUR_PROJECT_ID
```

4. Deploy the application:

```bash
mvn clean package appengine:deploy
```

## API Endpoints

### App Engine Specific Endpoints

- GET `/` - Home endpoint that confirms the application is running
- GET `/_ah/health` - Health check endpoint for App Engine

### User API

- GET `/api/users` - Get all users
- GET `/api/users/{id}` - Get user by ID
- POST `/api/users` - Create a new user
- PUT `/api/users/{id}` - Update an existing user
- DELETE `/api/users/{id}` - Delete a user
- GET `/api/users/search?name={name}` - Search users by name
- GET `/api/users/email/{email}` - Get user by email
- GET `/api/users/age/{age}` - Get users older than specified age

## Example API Usage

### Create a new user

```bash
curl -X POST https://YOUR-PROJECT-ID.appspot.com/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"New User","email":"new.user@example.com","age":27}'
```

### Get all users

```bash
curl -X GET https://YOUR-PROJECT-ID.appspot.com/api/users
```

### Get user by ID

```bash
curl -X GET https://YOUR-PROJECT-ID.appspot.com/api/users/1
```

### Update a user

```bash
curl -X PUT https://YOUR-PROJECT-ID.appspot.com/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Updated Name","email":"updated.email@example.com","age":31}'
```

### Delete a user

```bash
curl -X DELETE https://YOUR-PROJECT-ID.appspot.com/api/users/1
```
