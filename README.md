# Event Manager

A full-stack web application for managing events with user authentication. Built with Spring Boot backend and React frontend.

## Features

- User registration and login
- Create, read, update, and delete events
- Event details include title, description, department, date, and venue
- RESTful API backend
- Responsive React frontend

## Tech Stack

### Backend
- Java 17
- Spring Boot 3.5.5
- MongoDB
- Maven

### Frontend
- React 19
- Axios for API calls
- React Router for navigation

## Prerequisites

- Java 17 or higher
- Node.js and npm
- MongoDB (local or cloud instance)

## Installation and Setup

### Backend Setup

1. Navigate to the backend directory:
   ```
   cd back-end/eventsmanager
   ```

2. Configure MongoDB connection in `src/main/resources/application.properties`:
   ```
   spring.data.mongodb.uri=mongodb://localhost:27017/eventmanager
   ```

3. Build and run the application:
   ```
   ./mvnw spring-boot:run
   ```

The backend will start on `http://localhost:8080`.

### Frontend Setup

1. Navigate to the frontend directory:
   ```
   cd front-end/frontend-eventsmanager
   ```

2. Install dependencies:
   ```
   npm install
   ```

3. Start the development server:
   ```
   npm start
   ```

The frontend will start on `http://localhost:3000`.

## Usage

1. Register a new user or login with existing credentials.
2. View all events on the dashboard.
3. Create new events with required details.
4. Edit or delete existing events.

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login user

### Events
- `GET /api/events` - Get all events
- `GET /api/events/{id}` - Get event by ID
- `POST /api/events` - Create a new event
- `PUT /api/events/{id}` - Update an event
- `DELETE /api/events/{id}` - Delete an event

## Project Structure

```
event-manager/
├── back-end/
│   └── eventsmanager/          # Spring Boot application
│       ├── src/
│       │   ├── main/java/com/events/eventsmanager/
│       │   │   ├── controller/  # REST controllers
│       │   │   ├── model/       # Data models
│       │   │   ├── repository/  # Data repositories
│       │   │   ├── service/     # Business logic
│       │   │   └── config/      # Configuration classes
│       │   └── resources/       # Application properties
│       └── pom.xml
└── front-end/
    └── frontend-eventsmanager/  # React application
        ├── src/
        │   ├── components/      # React components
        │   └── ...
        └── package.json
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Open a Pull Request

## License

This project is licensed under the MIT License.