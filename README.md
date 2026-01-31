# E-Commerce Backend API (Spring Boot)

Production-style **REST API** for an e-commerce platform built with **Spring Boot**, featuring secure authentication, role-based access control, shopping cart and checkout flow, real payment processing via **Stripe**, and cloud-ready deployment.

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Security + JWT
- Spring Data JPA
- Stripe Checkout
- Maven
- PostgreSQL / MySQL
- Docker (deployment-ready)

---

## Core Features

- RESTful API design
- JWT-based authentication
- Role-Based Access Control (USER / ADMIN)
- Centralized request validation and error handling
- Shopping cart lifecycle management
- Secure checkout and payment processing with Stripe
- Environment-specific configuration using Spring Profiles
- Externalized secrets and cloud-ready configuration

---

## Architecture

- Layered architecture: Controller → Service → Repository
- DTO-based request and response models
- Stateless authentication
- Clear separation of business logic and infrastructure
- Designed for maintainability and testability

---

## Payments

- Stripe Checkout integration
- Secure payment session creation
- Supports test and production environments
- No sensitive credentials committed to source control

---

## Deployment

- Profile-based configuration (`dev`, `prod`)
- Application and database deployed independently
- Compatible with common cloud platforms (AWS, Render, Railway)

---

