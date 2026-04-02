# Student Management Java

A Java Maven desktop application for managing students, courses, and enrollments using a layered architecture:

- Model
- DAO
- Service
- Controller
- Frontend (Swing Admin Dashboard)

## Tech Stack

- Java 17
- Maven
- Hibernate ORM 6
- MySQL 8
- Swing (desktop UI)

## Project Structure

- src/main/java/model: JPA entities (`Student`, `Course`, `Enrollment`)
- src/main/java/dao: data access layer
- src/main/java/service: business/service layer
- src/main/java/controller: controller layer
- src/main/java/frontend: admin dashboard UI
- src/main/java/util: Hibernate utility/session management
- src/main/resources/hibernate.cfg.xml: Hibernate + DB config

## Prerequisites

1. Java 17 installed
2. Maven installed
3. MySQL running
4. Database created:

```sql
CREATE DATABASE student_management;
```

## Database Configuration

Edit DB credentials in:

- src/main/resources/hibernate.cfg.xml

Default values currently:

- URL: `jdbc:mysql://localhost:3306/student_management`
- Username: `root`
- Password: `root123`

## Build

```bash
mvn -DskipTests compile
```

## Run Admin Dashboard

Use compile + exec so resources are available on classpath:

```bash
mvn -DskipTests compile exec:java "-Dexec.mainClass=frontend.AdminDashboard"
```

## Core Functionalities

### Student

- registerStudent
- loginStudent
- getStudentById
- getStudentByEmail
- updateStudent
- deleteStudent
- getAllStudents

### Course

- addCourse
- getCourseById
- getAllCourses
- updateCourse
- deleteCourse
- searchCourses

### Enrollment

- enrollStudent
- getEnrollmentsByStudent
- getEnrollmentsByCourse
- isStudentEnrolled
- deleteEnrollment

## Notes

- Session and transaction handling are centralized in `util.hibernate`.
- `target` and IDE files are ignored via `.gitignore`.
- If you get Hibernate config errors, verify file exists at `src/main/resources/hibernate.cfg.xml`.

## Future Improvements

- Add validation and custom exceptions
- Add unit/integration tests
- Add unique constraint for `(student_id, course_id)` in enrollment table
- Migrate from `util.hibernate` class name to `HibernateUtil` for Java naming conventions
