# BloomDirect — Spring Boot 4 + JSP + MySQL

## Requirements
- JDK 17 (or newer; project compiles with Java 17)
- Maven 3.6.3+
- MySQL 8+
- STS / Eclipse with Maven support

## Import and run in STS
1. Extract this ZIP.
2. In STS: **File → Import → Maven → Existing Maven Projects**; select the `bloomdirect` folder.
3. Open `src/main/resources/application.properties`; change `spring.datasource.password` to your MySQL password.
4. In MySQL Workbench, run `database/bloomdirect.sql` to create schema and demo records.
5. Right-click project → **Maven → Update Project** (Force Update checked).
6. Right-click `BloomDirectApplication.java` → **Run As → Spring Boot App**.
7. Open `http://localhost:8080/`.

## Demo farmer login
- Email: `farmer@bloomdirect.com`
- Password: `farmer123`

## Main routes
- Customer home: `/` or `/home`
- Shop: `/shop`
- Product details: `/flower/{id}`
- Cart: `/cart`
- Guest checkout: `/checkout`
- Order tracking: `/track` (order ID + phone)
- Farmer login: `/farmer/login`
- Farmer inventory: `/farmer/inventory`
- Add flower: `/farmer/flower/add`
- Farmer orders: `/farmer/orders`

## Notes
- JSP views are under `src/main/webapp/WEB-INF/views` and cannot be served directly; controllers return view names.
- `pom.xml` uses Spring Boot **4.0.9**, WAR packaging, Java 17, Spring MVC, JPA, Tomcat Jasper and Jakarta JSTL.
- This is a learning/demo app. Farmer passwords are stored as plain text in the seed data and login example; do not deploy it publicly without password hashing, authorization hardening, CSRF protection, validation and secure image upload handling.
- Configure your local MySQL credentials before running.


## Farmer registration
- Open `/farmer/register` to create a farmer account.
- Registration requires name, unique email and a password of at least 8 characters.
- Passwords for newly registered accounts are stored using BCrypt hashing. Existing demo accounts with plain-text passwords continue to work; their password is upgraded to BCrypt after a successful login.
- After registration, sign in at `/farmer/login`.
