🚀 Spring Boot Enterprise Journey: Concept Revision
This document summarizes the core technical pillars implemented in this project, moving from basic CRUD to a professional, secure architecture.

🏗 1. Project Architecture (Layered Pattern)
We followed the Separation of Concerns principle to ensure the code is maintainable and testable.

Controller Layer (@RestController): The entry point. Handles HTTP requests and maps them to service methods.

Service Layer (@Service): The "Brain." Contains business logic, calculations, and coordinates data flow.

Repository Layer (JpaRepository): The data access abstraction. No SQL required; Spring Data JPA generates it for us.

Entity Layer (@Entity): The Blueprints. Java classes that represent PostgreSQL tables.

DTO Layer (Data Transfer Objects): The "Envelopes." Used to send only necessary data to the client, hiding sensitive fields like passwords.

🔐 2. Security & Identity (JWT)
We moved away from "Stateful" sessions to "Stateless" JWT Authentication.

BCrypt Hashing: Passwords are never stored in plain text. They are "salted and hashed" before saving to Postgres.

JWT Service: A utility class used to Sign (create) and Extract (read) tokens using a Secret Key.

Authentication Filter: A custom "Bouncer" (OncePerRequestFilter) that intercepts every request, checks for a Bearer token, and validates the user.

Security Context: A temporary storage (SecurityContextHolder) that holds the currently logged-in user's details for the duration of the request.

📊 3. Data Persistence & Relationships
We transitioned from H2 (In-memory) to PostgreSQL (Persistent).

One-to-Many (@OneToMany): One User owns many Tasks.

Many-to-Many (@ManyToMany): Multiple Users can belong to multiple Projects via a Join Table.

Lazy Loading: Hibernate only fetches related data when strictly requested to optimize performance.

Cascading: If a User is deleted, their associated Tasks are automatically deleted (CascadeType.ALL).

🛡 4. Resilience & Validation
We ensured the API doesn't "leak" errors or accept "bad" data.

Global Exception Handling: Used @RestControllerAdvice to catch errors globally and return a consistent JSON structure (ErrorResponse).

Bean Validation: Used annotations like @NotBlank, @Size, and @Email to enforce data rules at the entry point.

@Valid: An annotation in the Controller that triggers the validation check before the code even runs.

📡 5. Communication Flow (The Lifecycle of a Request)
Client sends a request with a JWT in the Authorization header.

Filter intercepts the request and validates the token.

SecurityConfig verifies if the user has permission to access the URL.

Controller receives the DTO, validates it, and passes it to the Service.

Service performs logic and uses the Repository to save/fetch from PostgreSQL.

GlobalExceptionHandler stands by to catch any errors and format them nicely.

Client receives a clean JSON response.

🚀 What's Next?
[ ] API Documentation: Implementing Swagger (OpenAPI).

[ ] Unit Testing: Writing tests with JUnit 5 and Mockito.

[ ] Dockerization: Packaging the app and Postgres into containers.