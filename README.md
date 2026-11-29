# Checkpoint Games

**A gaming e-commerce store with user accounts, role-based access and an admin panel**

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-6DB33F?logo=springsecurity&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-005F0F?logo=thymeleaf&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-7952B3?logo=bootstrap&logoColor=white)
![H2](https://img.shields.io/badge/H2%20Database-1021FF)

CPAN-228 Web Application Development · Fall 2026 · Professor Ly-Christin Mugisha

---

## About the Project

**Checkpoint Games** is an online store for video games, consoles, accessories and collectibles, built with **Spring Boot** and **Thymeleaf**. Customers can browse the catalog, staff members manage products, and administrators manage the catalog and the user accounts.

The project follows **Category 1: E-Commerce Platform** from the course framework and grows with each deliverable.

## Highlights

| Area | What it does |
|---|---|
| **Catalog** | Product list with **filters** (platform, brand, category), **sorting** (price, name, newest) and **server-side pagination** |
| **Products** | Create and edit forms with **server-side validation** and inline error messages, plus a product detail page |
| **Accounts** | **Registration** with unique username and email, **BCrypt** password hashing and a **custom styled login** |
| **Roles** | Three roles (**Customer**, **Staff**, **Admin**) that really restrict what each user can do |
| **Admin panel** | Admin-only area to **edit and delete products** and to **manage users** (change role, activate, deactivate, delete) |
| **Navbar** | Changes with the session: **Login / Register** for visitors, **user menu** for logged-in users, extra links by role |
| **Data** | Sample catalog loaded from `data.sql`: **18 products**, **8 brands**, **9 categories** |

## Team

| Developer | Main contributions |
|---|---|
| **Kensel Sepulveda** | Repository and project setup · domain model (entities, enums, repositories) · `ProductService` · sample data · product create/edit forms with validation · product detail page · Spring Security configuration · registration and `UserDetails` · user roles · admin panel |
| **Christian Kiyimba** | Shared Thymeleaf layout fragments (head, navbar, footer) · role-aware navbar using `sec:authorize` · Home, About and Info pages with `HomeController` · styled login, register and access-denied pages · profile page with `ProfileController` · product catalog list view |

##  Tech Stack

| Layer | Technology |
|---|---|
| **Language / Build** | Java · Maven (Maven Wrapper included) |
| **Framework** | Spring Boot · Spring Web |
| **Views** | Thymeleaf with reusable fragments · Bootstrap 5 (dark theme) |
| **Persistence** | Spring Data JPA · H2 in-memory database |
| **Security** | Spring Security · BCrypt · CSRF protection |
| **Validation** | Jakarta Bean Validation |

## Roles and Permissions

| Capability | Visitor | Customer | Staff | Admin |
|---|:---:|:---:|:---:|:---:|
| Home, About, Info pages | ✅ | ✅ | ✅ | ✅ |
| Browse catalog and product details | ✅ | ✅ | ✅ | ✅ |
| Register and log in | ✅ | – | – | – |
| View own profile | ❌ | ✅ | ✅ | ✅ |
| **Create and edit products** | ❌ | ❌ | ✅ | ✅ |
| **Admin panel** (delete products, manage users) | ❌ | ❌ | ❌ | ✅ |

> Public registration always creates a **Customer**. Only an **Admin** can promote a user to Staff or Admin. An admin cannot change, deactivate or delete their own account.

## Test Accounts

These accounts are created automatically every time the application starts.

| Role | Username | Password |
|---|---|---|
| **Admin** | `admin` | `Admin123!` |
| **Staff** | `staff` | `Staff123!` |
| **Customer** | `customer` | `Customer123!` |

## Main Routes

| Route | Access |
|---|---|
| `/` · `/about` · `/info` | Public |
| `/products` · `/products/{id}` | Public |
| `/register` · `/login` | Public |
| `/profile` | Any logged-in user |
| `/products/new` · `/products/{id}/edit` | **Staff, Admin** |
| `/admin` · `/admin/products` · `/admin/users` | **Admin only** |

## Domain Model

Implemented so far: **Product**, **Brand**, **Category** and **User**, with the enums `Platform`, `AgeRating` and `Role`.

```mermaid
erDiagram
    BRAND ||--o{ PRODUCT : makes
    CATEGORY ||--o{ PRODUCT : classifies

    PRODUCT {
        Long id PK
        String name
        String description
        Platform platform
        AgeRating ageRating
        BigDecimal price
        String imageUrl
        LocalDate releaseDate
        LocalDateTime createdAt
    }
    BRAND {
        Long id PK
        String name UK
        String description
        String country
    }
    CATEGORY {
        Long id PK
        String name UK
        String description
    }
    USER {
        Long id PK
        String username UK
        String email UK
        String password
        String fullName
        Role role
        boolean enabled
        LocalDateTime registeredAt
    }
```

**Planned for the next deliverables:** `DistributionCentre`, `Inventory`, `Order` and `OrderItem`.

## How to Run

**Requirements:** the JDK version configured in `pom.xml` (the same one used in the course labs). Maven is included through the Maven Wrapper.

**1. Clone the repository**

```bash
git clone https://github.com/KenselSecE/checkpoint-games.git
```

**2. Start the application**

- In **IntelliJ IDEA**: open the project and run `CheckpointGamesApplication`, **or**
- From a terminal in the project folder:

| System | Command |
|---|---|
| Windows | `mvnw.cmd spring-boot:run` |
| macOS / Linux | `./mvnw spring-boot:run` |

**3. Open the store**

Go to **http://localhost:8080** and log in with one of the test accounts listed above.

> **Note:** the H2 database is **in memory**. The products, brands and categories (`data.sql`) and the test users (`DataInitializer`) are recreated on every start, so changes made while the app is running are lost when it stops. Product images use placeholder URLs.

## Project Structure

```text
src/main/java/com/checkpointgames/checkpoint_games
├── config        SecurityConfig, DataInitializer
├── controller    Home, Product, Auth, Profile and Admin controllers
├── model         Entities and enums (Product, Brand, Category, User, Role...)
├── repository    Spring Data JPA repositories
└── service       ProductService, UserService

src/main/resources
├── templates     Thymeleaf pages, shared fragments and admin pages
└── data.sql      Sample catalog data
```

## Project Status

| Milestone | Status |
|---|:---:|
| **Assignment 0**: Planning, domain model, wireframes | ✅ Done |
| **Deliverable 1**: Spring Web, Thymeleaf and JPA | ✅ Done |
| **Deliverable 2**: Security and User Management | ✅ Done |
| **Deliverable 3**: Microservices and Advanced Features | ⏳ Not started |
