Spring Boot REST API for user management with role-based access control and security. The project implements user registration, authentication, password change, profile editing, user creation by an administrator, user blocking and deletion, as well as access distribution based on roles.

The project is built using Java Spring Boot on the backend with Spring Security for authentication and authorization. Spring Data JPA (Hibernate) is used as the ORM framework. The application supports PostgreSQL and MySQL databases, which can be configured as needed. Docker and Docker Compose are used for containerization, Postman is used for API testing, and Git with GitHub is used for version control.

The application follows a classic layered architecture: Controller → Service → Repository → Database. Controllers handle HTTP requests and return responses to the client, services contain the business logic, and repositories provide data access using Spring Data JPA.

The core entities of the system are User and Permission. The User entity represents a system user and implements UserDetails. The Permission entity represents a user role and implements GrantedAuthority. The relationship between User and Permission is implemented as a many-to-many association through the users_permissions table, allowing a user to have multiple roles.

To run the project, the repository must be cloned from GitHub and the database connection must be configured in application.properties or application.yml by specifying the database URL, username, and password. The project can be built using Maven or Gradle and then started as a JAR file. After startup, the application is available at http://localhost:8080
.

The project also supports running via Docker. Containers can be built and started using Docker Compose, stopped when no longer needed, and logs can be viewed through standard Docker commands.

Database schema management is handled through automatic updates using Hibernate with the spring.jpa.hibernate.ddl-auto=update setting, which creates and updates tables at application startup. If required, the project can be extended to use Flyway or Liquibase for database migrations.

The API provides endpoints for authentication, user operations, administrative functions, and manager-specific access. Authentication endpoints include user registration and login. Users can retrieve and update their profile information and change their password. Administrators can create users, block and unblock them, assign roles, and delete users. Manager-specific endpoints are accessible only to users with the ROLE_MANAGER role.

The role model includes ROLE_USER as a basic user role, ROLE_MANAGER for access to manager functionality, and ROLE_ADMIN for full user management access. Access to API endpoints is restricted using the @PreAuthorize annotation.

Postman is used to test the API, with requests executed using Basic Authentication. Authorization is performed by sending a Base64-encoded email and password in the Authorization header. The Postman collection includes requests for user registration, authentication, retrieving the current user, changing passwords, updating profiles, creating users as an administrator, blocking and unblocking users, and verifying role-based access.

The project is implemented in accordance with REST principles, separation of concerns, and security best practices. The layered code structure simplifies maintenance and future extension. The project is ready for demonstration and defense and can also serve as a solid foundation for a real-world backend application.

Contacts

Author: Islam Uzakov
Project: FinalProjectSoft
GitHub: https://github.com/MegaZhaba/finalProjectSoft
