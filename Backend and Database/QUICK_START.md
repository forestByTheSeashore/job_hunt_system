# University Employment Data Analytics Platform – Quick Start

## Environment Setup

### Prerequisites
- **JDK**: 21 (or a compatible long-term support version)  
- **Maven**: 3.6+  
- **MySQL**: 8.0+  
- **Redis**: 6.0+  
- **IDE**: IntelliJ IDEA, Eclipse, or VS Code with Java support

### Installation Checklist

1. **JDK**
   ```bash
   export JAVA_HOME=/path/to/jdk21
   export PATH=$JAVA_HOME/bin:$PATH
   ```

2. **Maven**
   ```bash
   export MAVEN_HOME=/path/to/maven
   export PATH=$MAVEN_HOME/bin:$PATH
   ```

3. **MySQL**
   ```bash
   sudo apt-get install mysql-server      # Ubuntu / Debian
   sudo systemctl enable --now mysql
   ```

4. **Redis**
   ```bash
   sudo apt-get install redis-server      # Ubuntu / Debian
   sudo systemctl enable --now redis
   ```

## Project Deployment

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd employment-platform
   ```

2. **Database provisioning**
   ```sql
   CREATE DATABASE employment_platform CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

   CREATE USER 'employment'@'localhost' IDENTIFIED BY 'employment123';
   GRANT ALL PRIVILEGES ON employment_platform.* TO 'employment'@'localhost';
   FLUSH PRIVILEGES;
   ```

   ```bash
   mysql -u root -p employment_platform < database_design.sql
   ```

3. **Configuration**
   Update `src/main/resources/application.yml`:
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/employment_platform?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
       username: employment
       password: employment123
     redis:
       host: localhost
       port: 6379
       password:
   ```

4. **Build and run**
   ```bash
   mvn clean package -DskipTests
   java -jar target/employment-platform-1.0.0.jar
   ```

   or run with Maven:
   ```bash
   mvn spring-boot:run
   ```

## Smoke Testing

```bash
curl http://localhost:8080/actuator/health

curl -X POST http://localhost:8080/api/job/page \
  -H "Content-Type: application/json" \
  -d '{"current": 1, "size": 10}'
```

## Project Layout Recap

```
employment-platform/
├── src/main/java/com/university/employment/
│   ├── controller/      # HTTP endpoints
│   ├── service/         # Business logic
│   ├── mapper/          # MyBatis-Plus mappers
│   ├── entity/          # ORM entities
│   ├── dto/             # Request DTOs
│   ├── vo/              # Response view objects
│   ├── enums/           # Enumerations
│   ├── config/          # Spring configuration
│   ├── utils/           # Utilities
│   └── common/          # Shared response wrappers
├── src/main/resources/
│   ├── mapper/          # SQL mapper XML files
│   └── application.yml  # Application configuration
└── pom.xml              # Maven build file
```

## Development Tips

- Use `@Valid` and Hibernate Validator for payload validation.  
- Wrap responses with `Result` / `PageResult`.  
- Keep database access within mapper interfaces; avoid embedding SQL in services.  
- Leverage MyBatis-Plus pagination interceptor for all list endpoints.  
- Commit conventions: English commit messages, feature-scoped branches.

### Common Maven commands
```bash
mvn clean            # Remove build output
mvn compile          # Compile sources
mvn test             # Run unit tests
mvn package          # Build shaded JAR
mvn package -DskipTests
mvn spring-boot:run  # Run in dev mode
```

### Troubleshooting

- **Port in use**  
  ```bash
  lsof -i :8080
  kill -9 <PID>
  ```

- **Database connection errors**  
  Ensure MySQL is running, credentials match, and firewall rules allow TCP 3306.

- **Redis connection errors**  
  Confirm Redis is running locally or update host/port in `application.yml`.

- **Dependency download failures**  
  ```bash
  mvn clean install -U
  mvn dependency:purge-local-repository
  ```

## Production Considerations

- Configure JVM options (e.g., `-Xms2g -Xmx4g -XX:+UseG1GC`) for sustained load.  
- Enable SQL slow query logging and connection pool monitoring.  
- Introduce Redis eviction policies and cache penetration safeguards.  
- Rotate log files and ship them to centralized storage (ELK, Loki, etc.).  
- Set up alerts for application errors, database health, and cache saturation.

## Support

If you encounter issues:
1. Review this quick start guide and the detailed `README.md`.  
2. Check the project issue tracker.  
3. Reach out to the maintainers with reproducible steps.
