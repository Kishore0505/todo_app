
---

```markdown
# ToDo App

A simple yet effective task management application built with Spring Boot, MySQL, and a styled HTML/CSS/JS frontend.

## Features
- Add new tasks.
- View all tasks.
- Delete tasks.
- Mark tasks completed (via update endpoint).
- REST APIs built in Spring Boot.

## Tech Stack
- **Backend:** Spring Boot, Spring Data JPA
- **Frontend:** HTML, CSS, JavaScript
- **Database:** MySQL
- **Tools:** IntelliJ IDEA / VS Code

## Setup Instructions
1. Clone the repository.
2. Update `application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/todoapp
   spring.datasource.username=root
   spring.datasource.password=yourpassword
   spring.jpa.hibernate.ddl-auto=update
