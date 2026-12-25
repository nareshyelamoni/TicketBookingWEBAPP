
# Ticket Booking Web Application

A Spring Boot-based Ticket Booking Web Application that consumes REST APIs from an independent Ticket Booking backend service using RestTemplate.

The application provides a user-friendly interface for passenger registration, ticket booking, and ticket retrieval using Thymeleaf.

## Features

- Passenger registration using Thymeleaf forms
- Ticket booking and ticket number generation
- Retrieve ticket details using ticket number
- Display passenger and journey information
- Display ticket status and ticket price
- REST API integration using RestTemplate
- JSON serialization and deserialization
- Spring MVC-based web architecture
- Independent frontend and backend applications

## Technologies Used

| Technology | Purpose |
|------------|---------|
| Java 25 | Programming Language |
| Spring Boot | Application Framework |
| Spring MVC | Web Application Development |
| Thymeleaf | Template Engine |
| RestTemplate | REST API Communication |
| Jackson | JSON Data Conversion |
| HTML | User Interface |
| Maven | Dependency Management |
| MySQL | Backend Database |
| Swagger UI | Backend API Documentation |
| Git & GitHub | Version Control |

## System Architecture

```mermaid
flowchart TD
    A[Client Browser] <--> B[Thymeleaf UI]
    B <--> C[Spring MVC Controller]
    C <--> D[Ticket Service]
    D <-->|RestTemplate - HTTP and JSON| E[Ticket Booking REST API]
    E <--> F[Spring Data JPA]
    F <--> G[(MySQL Database)]
```

## Application Architecture

The system consists of two independent Spring Boot applications.

| Application | Port | Responsibility |
|-------------|------|----------------|
| TicketBookingWEBAPP | 8484 | REST API Consumer |
| TicketBookingApp | 8485 | REST API Provider |

The web application communicates with the backend REST API using RestTemplate.

## Project Structure

```text
TicketBookingWEBAPP/
├── src/main/java/
│   └── com.naresh.TicketBookingWEBAPP/
│       ├── model/
│       │   ├── Passenger.java
│       │   └── Ticket.java
│       ├── service/
│       │   ├── ITicketService.java
│       │   └── TicketService.java
│       ├── web/
│       │   └── TicketController.java
│       └── TicketBookingWebappApplication.java
├── src/main/resources/
│   ├── templates/
│   │   ├── index.html
│   │   ├── ticket-form.html
│   │   └── ticket-info.html
│   └── application.properties
├── .gitignore
├── pom.xml
└── README.md
```

## Web Application Endpoints

| HTTP Method | Endpoint | Description |
|-------------|----------|-------------|
| GET | /passenger-form | Display passenger registration form |
| POST | /book-ticket | Book a passenger ticket |
| GET | /ticket-form | Display ticket search form |
| GET | /get-ticket | Retrieve ticket information |

## Backend REST API Endpoints

Base URL:

```text
http://localhost:8485/TicketBookingApp/api/book-ticket
```

| HTTP Method | Endpoint | Description |
|-------------|----------|-------------|
| POST | /get-ticketnumber | Register passenger and return ticket number |
| GET | /get-ticket/{ticketNumber} | Retrieve complete ticket details |

## Sample Passenger Request

```json
{
    "pid": 101,
    "name": "Naresh",
    "depature": "Hyderabad",
    "arrival": "Bangalore",
    "dateOfJourney": "2026-12-28"
}
```

## Sample Ticket Response

```json
{
    "ticketNumber": 101,
    "name": "Naresh",
    "depature": "Hyderabad",
    "arrival": "Bangalore",
    "dateOfJourney": "2026-12-28",
    "status": "Confirmed",
    "ticketPrice": 555.55
}
```

## Application Workflow

1. The user opens the passenger registration form.
2. The user enters passenger and journey details.
3. The Spring MVC controller receives the form data.
4. TicketService sends a POST request to the backend API using RestTemplate.
5. The backend registers the passenger in the database.
6. The generated ticket number is returned to the web application.
7. The user searches for the ticket using the ticket number.
8. The web application sends a GET request to the backend.
9. Complete ticket information is displayed using Thymeleaf.

## Application Configuration

```properties
spring.application.name=TicketBookingWEBAPP
server.port=8484
server.servlet.context-path=/TicketBookingWebApp

spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html
spring.thymeleaf.cache=false
```

## How to Run

### Prerequisites

- Java 25
- Maven
- MySQL
- TicketBookingApp REST API
- Eclipse, IntelliJ IDEA or VS Code

### Step 1: Clone the Repository

```bash
git clone https://github.com/nareshyelamoni/TicketBookingWEBAPP.git
cd TicketBookingWEBAPP
```

### Step 2: Start the Backend Application

Configure the MySQL database and start the TicketBookingApp REST API on port 8485.

### Step 3: Start the Web Application

```bash
mvn spring-boot:run
```

### Step 4: Access the Application

Passenger Registration:

http://localhost:8484/TicketBookingWebApp/passenger-form

Ticket Search:

http://localhost:8484/TicketBookingWebApp/ticket-form

Backend Swagger UI:

http://localhost:8485/TicketBookingApp/swagger-ui/index.html

## Key Learning Outcomes

- Understanding REST API provider-consumer architecture
- Communication between independent Spring Boot applications
- Consuming REST APIs using RestTemplate
- Handling HTTP requests and responses
- Working with ResponseEntity
- JSON serialization and deserialization
- Thymeleaf form binding using ModelAttribute
- Spring MVC layered architecture
- Debugging HTTP 404 and 500 errors
- Understanding context paths and endpoint mappings

## Future Enhancements

- Spring Security and JWT authentication
- Passenger login and registration
- Ticket cancellation
- Dynamic ticket price calculation
- Seat availability management
- Payment gateway integration
- Global exception handling
- Input validation
- Responsive UI using Bootstrap
- Migration from RestTemplate to RestClient
- Docker containerization
- Cloud deployment

## Author

**Yelamoni Naresh**

MCA Graduate | Aspiring Java Full Stack Developer

GitHub: https://github.com/nareshyelamoni

---

If you find this project useful, consider giving it a star.
