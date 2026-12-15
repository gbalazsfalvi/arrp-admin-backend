# ARRP Admin — backend

Spring Boot backend of the administration panel for **American Reality Roleplay (ARRP)**, a Hungarian GTA V roleplay community on FiveM with more than 50,000 registered players. A hobby project I have developed since December 2021.

Together with the Angular app in [arrp-admin-frontend](https://github.com/gbalazsfalvi/arrp-admin-frontend), server staff use it to manage players, vehicles, the car shop, bank accounts, bans, jobs and job grades, duty records and inventories stored in the game server's database.

## Highlights

- **Layered Maven multi-module build**: `domain` holds the business logic, `repository` the MyBatis data access and Flyway migrations, `springboot` the REST API, security and mail.
- **Contract-first REST API**: the OpenAPI specifications in `springboot/src/main/resources/apis` generate the API interfaces and models; MapStruct maps them to domain objects.
- **Administrator security**: password login plus one-time e-mail codes (HOTP), session cookies, permission keys and locking of administrator accounts.
- **Notifications**: HTML e-mails in English and Hungarian (Thymeleaf) and audit messages to Discord webhooks.
- **Game-server integration**: reads live player data from the FiveM server endpoints.
- **Container image** built with Jib.

## Tech stack

Java 11 · Spring Boot 2.2 · MyBatis · MySQL · Flyway · OpenAPI Generator · MapStruct · Thymeleaf · Maven · Jib

## Run locally

Requirements: JDK 11 or newer, Maven and a MySQL database.

```sh
export DB_URL="jdbc:mysql://localhost:3306/arrp"
export DB_USERNAME=arrp
export DB_PASSWORD=change-me
mvn -DskipTests -Djib.skip=true package
java -jar springboot/target/arrp-admin-springboot-0-SNAPSHOT.jar
```

Optional settings: `SERVER_PORT`, `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD`, `ADMIN_MAIL_FROM` and `APP_URL`. See [application.properties](springboot/src/main/resources/application.properties).

## About this public copy

- The complete commit history since 2021 is kept, with the original dates.
- Before publication, credentials, database URLs, server IP addresses, internal hostnames, Discord webhook URLs and build archives were removed from every commit, and the author identity was unified. Webhook URLs now read `https://discord.com/api/webhooks/REDACTED`, so Discord notifications are inactive in this copy.
- The project was bootstrapped in December 2021 from an existing Spring Boot / Angular project template. Its Java packages and Maven coordinates were renamed in 2026. The database table names (`TRANSLATOR_*`) and the API base path were kept, so existing databases and the frontend continue to work.
