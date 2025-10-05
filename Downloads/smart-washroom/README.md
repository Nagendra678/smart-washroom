# Smart Washroom (Java 8 + Spring Boot) - com.nagendra.smartwashroom

This is a ready-to-run Spring Boot project (H2 in-memory DB) for the Smart Washroom example.

## Run
1. Java 8 and Maven installed.
2. From project root:
   ```bash
   mvn clean package
   mvn spring-boot:run
   ```
3. H2 console: http://localhost:8080/h2-console  (JDBC URL: jdbc:h2:mem:smartwashroomdb)

## Sample endpoints
- POST /api/washrooms
- POST /api/readings
- GET  /api/readings/{washroomId}
- GET  /api/alerts

