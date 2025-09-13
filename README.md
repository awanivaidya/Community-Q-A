# Community Q\&A Backend (Java + JDBC + MySQL)

A backend-only implementation of a community-driven Q\&A platform, inspired by Reddit and Quora. This project demonstrates **Java JDBC** database connectivity with a **MySQL relational schema**, focusing on backend features like users, spaces, questions, answers, comments, and voting.

---

## Features

* **Users**: Create and list users with profile details.
* **Spaces**: Join communities, assign topics, and manage memberships.
* **Questions**: Post questions in spaces with details.
* **Answers**: Write and view answers to questions.
* **Comments**: Support nested comments on answers and other comments.
* **Votes**: Cast upvotes/downvotes on questions, answers, and comments.
* **CLI**: Interactive command-line interface to perform all operations.

---

## Tech Stack

* **Java 17+ / JDBC** – backend logic and DB connectivity.
* **MySQL** – relational database for schema + data.
* **SQL** – normalized schema with foreign keys and indexes.
* **CLI Interface** – simple text-based interaction for demo purposes.

---

## ER Diagram

![ER Diagram](ERDIAGRAM_2x.png)
---

## Quick Start

### 1. Database Setup

```bash
mysql -u root -p < schema.sql
mysql -u root -p <sample.sql
```

### 2. Compile & Run Java CLI

Make sure you have **MySQL Connector/J** in your classpath.

```bash
javac -cp .:mysql-connector-j-8.3.0.jar connector.java
java -cp .:mysql-connector-j-8.3.0.jar connector
```

---

## Learning Outcomes

* Hands-on practice with **JDBC + SQL integration**.
* Designed a **normalized relational schema** with real-world entities.
* Implemented **CRUD operations** for a Q\&A system.
* Demonstrated ability to build backend apps without relying on frontend.

---

## Notes

* This project is backend-only (no frontend).
* Focuses on database design, backend logic, and CLI interaction.
* Ideal for demonstrating **database skills in interviews**.

---

## License

MIT License – free to use and modify.
