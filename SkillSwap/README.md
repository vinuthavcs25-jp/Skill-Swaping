# SkillSwap — Student Skill Exchange Platform

A Java 17 + Spring Boot + MySQL application. Students can publish skills they can teach, discover skills, send learning requests, accept/decline incoming requests, and maintain a learner profile.

## Included features
- Responsive landing page, member registration and login (BCrypt password hashing).
- Skill marketplace with keyword search, category, level and learning mode.
- Skill exchange offers: list what you can teach and what you hope to learn in return.
- Learning requests with optional intro message; offer owners can accept or decline.
- Personal dashboard with contribution, community and request summaries.
- Editable learner profile: headline, location/campus, interests, offered skills and learning goals.
- MySQL persistence; schema tables are created/updated by Hibernate.
- Dockerfile and Render Blueprint (`render.yaml`) for deployment.

## Requirements
- JDK 17+
- Maven 3.9+ (or use the Maven wrapper supplied by your IDE)
- MySQL 8+

## Run locally
1. Create a MySQL database named `skillswap` (or let the JDBC URL create it if your MySQL user has permission).
2. Set environment variables, or use defaults:
   - `DB_URL=jdbc:mysql://localhost:3306/skillswap?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`
   - `DB_USERNAME=root`
   - `DB_PASSWORD=your_mysql_password`
3. From this folder run: `mvn spring-boot:run`
4. Open `http://localhost:8080`, create an account, sign in.

In IntelliJ: Open the folder containing `pom.xml`, trust the project, wait for Maven import, then run `SkillSwapApplication`.

## Deploy on Render (Blueprint provisions both services)

The included `render.yaml` defines:
- `skillswap-mysql`: a private MySQL 8 Docker service with a persistent disk.
- `skillswap`: the public Java/Spring Boot web service.

The Blueprint automatically generates the MySQL passwords and passes the private MySQL host, port, database name, username and password to the Java service. The Docker container waits for the MySQL TCP port to become reachable before launching Spring Boot. Hibernate is configured with the MySQL dialect explicitly.

### Important cost requirement
The MySQL private service uses Render's `starter` plan and a 10 GB persistent disk. **This is not a free all-in-one deployment.** Check the current price shown by Render before confirming the Blueprint. The Java web service is configured on the free plan, but the MySQL service is paid.

### Deployment steps
1. Upload/push the complete contents of this `SkillSwap` folder to the root of your GitHub repository. `render.yaml`, `Dockerfile`, `Dockerfile.mysql`, and `pom.xml` must all be at the repository root.
2. In Render, choose **New → Blueprint** and connect the GitHub repository/branch containing these files.
3. Review the Blueprint. It creates both the private MySQL service and the public Java service. Review the displayed cost before applying.
4. Wait for `skillswap-mysql` to finish initializing, then for `skillswap` to build and deploy.
5. Open the public `skillswap` service URL ending in `onrender.com`.

Do not manually type database passwords into GitHub or commit them to source control. Render generates the database credentials and wires them between the services.

### If deployment still fails
- If the MySQL service itself fails, open its **Logs** in Render. The Java application cannot connect until the MySQL service is healthy.
- If Java logs say `DB_HOST is not set`, confirm that the `skillswap` service was created from this repository's `render.yaml` Blueprint.
- If Java logs say MySQL is not reachable, confirm both services are in the same Render workspace and region and that the MySQL service is running.
- If Hibernate reports a database access error after the TCP wait, inspect the MySQL service logs and verify the generated username/password environment variables are present on both services.
- For local development, use a local MySQL 8 server and set `DB_USERNAME` and `DB_PASSWORD` as described above.

## Important deployment notes
- Do not commit database passwords to GitHub.
- The Render web service can deploy successfully only after the external MySQL database is reachable from Render.
- If your MySQL provider requires a CA certificate or a special SSL URL, follow that provider's connection instructions.
- Free hosting/database availability and sleep limits depend on the providers' current plans.
- This package is configured for MySQL, not PostgreSQL.

## Project structure
```
SkillSwap/
├── Dockerfile
├── render.yaml
├── pom.xml
└── src/main/
    ├── java/com/skillswap/
    │   ├── SkillSwapApplication.java
    │   ├── config/SecurityConfig.java
    │   ├── controller/WebController.java
    │   ├── model/
    │   ├── repo/
    │   └── service/
    └── resources/
        ├── application.properties
        ├── static/css/style.css
        └── templates/
```

## Troubleshooting
- `Blueprint file render.yaml not found`: verify `render.yaml` is committed at the root of the selected GitHub branch (usually `main`), not inside an extra nested folder.
- Database connection error: verify host/port/database/user/password, remote access permissions, SSL requirements and IP allowlisting.
- Port errors: the app reads Render's `PORT` environment variable automatically.
- Java version: Docker image uses Java 17.
