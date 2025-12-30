Event Management System - Spring Boot
A simple Event Management CRUD application built with Spring Boot, providing REST API endpoints for managing events.

🚀 Quick Start
Prerequisites
Java 17+

Maven 4.0.1+

Postman (for API testing)

Installation
bash
git clone https://github.com/yourusername/event-management.git
cd event-management
mvn spring-boot:run
📌 API Endpoints
Method	Endpoint	Description
POST	/events	Create new event
GET	/events	Get all events
GET	/events/{id}	Get event by ID
PUT	/events/{id}	Update event
DELETE	/events/{id}	Delete event
📝 Usage Examples
Create Event
bash
curl -X POST http://localhost:9090/events \
  -H "Content-Type: application/json" \
  -d '{"name":"Spring Boot Workshop","date":"2024-05-15"}'
Get All Events
bash
curl http://localhost:9090/events
⚙️ Configuration
Server Port: 9090 (configurable in application.properties)

Database: H2 in-memory database

H2 Console: http://localhost:9090/h2-console

🏗️ Project Structure
text
src/main/java/com/example/eventmanagement/
├── controller/      # REST Controllers
├── entity/         # JPA Entities
├── repository/     # Data Repositories
└── service/        # Business Logic

Access Points:

API: http://localhost:9090/events

Web Interface: http://localhost:9090/ (if enabled)

H2 Console: http://localhost:9090/h2-console

JDBC URL: jdbc:h2:mem:eventdb
Username: sa
Password: (leave blank)
