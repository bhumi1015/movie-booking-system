# Movie Ticket Booking System (Spring Boot Full-Stack)

A full-stack ticket booking application built with Java and Spring Boot featuring an interactive seat-selection UI, RESTful APIs, and optimistic locking to prevent double-booking race conditions.

## Tech Stack
* **Backend:** Java 21, Spring Boot (Spring Web, Spring Data JPA)
* **Frontend:** Vanilla HTML5, CSS3, JavaScript (Fetch API)
* **Database:** H2 In-Memory Database
* **Build Tool:** Maven

## Key Features
* **Interactive Seat Booking UI:** Real-time seat grid (`A1`–`A10`) showing available vs. booked seats with instant booking feedback.
* **Concurrency Protection (Optimistic Locking):** Uses JPA `@Version` on the `Seat` entity alongside `@Transactional` service boundaries to block simultaneous double-bookings with `HTTP 409 Conflict`.
* **Layered Backend Architecture:** Clean separation across `Controller`, `Service`, `Repository`, and `Model` layers.

## API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/movies` | Retrieve all movies |
| `POST` | `/api/movies` | Add a new movie |
| `POST` | `/api/shows` | Create a show and auto-generate seats |
| `GET` | `/api/movies/{movieId}/shows` | List showtimes for a movie |
| `GET` | `/api/shows/{showId}/seats` | List available seats for a show |
| `POST` | `/api/bookings` | Book a seat (`201 Created` on success, `409 Conflict` if taken) |
| `GET` | `/api/bookings?email={email}` | View booking history by customer email |

## How to Run Locally
1. Clone the repository:
   ```bash
   git clone [https://github.com/bhumi1015/movie-booking-system.git](https://github.com/bhumi1015/movie-booking-system.git)
   cd movie-booking-system
