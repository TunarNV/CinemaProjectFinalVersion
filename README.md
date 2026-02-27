# 🎬 Cinema Management System

🚀 **Tech Stack**

- **Java 17** (Compiler 17, SDK 25)
- **Spring Boot**
- **Spring Security + JWT**
- **Spring Data JPA**
- **MySQL**
- **MapStruct**
- **Lombok**
- **Swagger (OpenAPI 3)**
- **Maven / Gradle**

---

## 🧱 Architecture

The project follows **layered architecture**:

- **Controller**
- **Service**
- **Repository**
- **Entity**
- **DTO**
- **Mapper**
- **Security (JWT)**

**Key Features:**

- Separation of concerns
- Clean logging
- Transaction management
- Global exception handling

---

🔐 **Authentication & Authorization**

- JWT-based authentication
- Role-based authorization (**ADMIN**, **USER**)
- Password encryption using BCrypt
- Secure endpoints with Spring Security

**Roles & Permissions:**

| Role  | Permissions                   |
|-------|-------------------------------|
| ADMIN | Full access (CRUD operations) |
| USER  | Booking, ticket operations    |

---

📦 **Project Features**

### 🎥 Movie Management
- Create, update, delete movies
- Assign category to movie
- View movie list

### 🏢 Cinema & Hall Management
- Create cinema
- Add cinema halls
- Manage seats per hall

### 🪑 Seat Management
- Create seats
- Check seat availability
- Handle seat prices (**BigDecimal**)

### 🗓 Session Management
- Create movie sessions
- Define session time
- Link movie + hall

### 🎟 Booking System
- Reserve ticket
- Prevent double booking
- Ticket statuses:
    - RESERVED
    - CONFIRMED
    - CANCELLED

### 💳 Payment Simulation
- Confirm ticket payment
- Update ticket status after payment

### 🔄 Booking Flow
1. User registers / logs in
2. JWT token is generated
3. User selects session + seat
4. Ticket is reserved
5. Payment is simulated
6. Ticket becomes CONFIRMED  


## 🗄 Database

- **Database:** MySQL
- **Main Entities:**
    - User
    - Category
    - Movie
    - Cinema
    - CinemaHall
    - Seat
    - Session
    - Ticket
    - Payment

---

## 👨‍💻 Author

Developed by **Tunar Namazov**