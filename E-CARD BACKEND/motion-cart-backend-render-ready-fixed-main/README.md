# Motion Cart Backend (Render-ready)

Minimal Spring Boot backend implementing Products, Users, Orders with:
- MySQL + JPA/Hibernate (spring.jpa.hibernate.ddl-auto=update)
- JWT authentication (login/register endpoints)
- Product search by name
- Order creation updates product stock
- Unit tests (JUnit 5 + Mockito)
- Integration test with H2

## Run locally (MySQL)
1. Edit `src/main/resources/application.properties` and set your MySQL credentials and URL.
2. Build: `mvn -U -DskipTests=false package`
3. Run: `java -jar target/motion-cart-backend-0.0.1-SNAPSHOT.jar` or `mvn spring-boot:run`

## Run tests
`mvn test`

## Render or Railway
- Ensure environment variables or `application.properties` match the managed DB credentials.
- Set `app.jwt.secret` env var or change `application.properties` before deploying.
- Use the generated jar from `target/` for deployment.

## Notes
- Passwords are stored encoded with BCrypt.
- This project uses Lombok; ensure your IDE has Lombok enabled.
- Sample data is in `src/main/resources/data.sql`.

