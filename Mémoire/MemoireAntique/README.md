# Mémoire Antique Management System

Mémoire Antique is a Java EE/JSP/MySQL antique store management system built for the CS5003NI Coursework 2 requirements. It uses MVC packages, DAO classes, service-layer business logic, servlet filters, JSP views, pure CSS, and a MySQL schema with realistic seed data.

## Included Features

- Customer portal: registration, login, profile update, password reset, wishlist, cart, checkout, order history, order cancellation.
- Staff portal: inventory CRUD, image URL/upload support, low-stock alerts, order status workflow.
- Admin portal: users, roles, account activation, categories, eras, discounts, contact messages, reports, and fine/penalty management.
- Security: session login, role-based filters, account lockout after 5 failed attempts, password hashing.
- Frontend: pure CSS responsive layout inspired by the `stitch_m_moire_antique_digital_gallery` digital curator visuals.

## Project Structure

```text
MemoireAntique/
  database/memoire_antique_schema.sql
  src/main/java/
    controller/
    dao/
    filter/
    model/
    service/
    util/
  src/main/webapp/
    WEB-INF/views/
    WEB-INF/lib/mysql-connector-j-9.6.0.jar
    assets/css/style.css
    assets/js/main.js
```

## Database Setup

1. Open phpMyAdmin or MySQL command line.
2. Run `database/memoire_antique_schema.sql`.
3. Default database name: `memoire_antique_db`.
4. Default DB credentials in `dao.DBConnection`: user `root`, blank password.

Demo logins:

- Admin: `admin@memoireantique.com` / `Admin@1234`
- Staff: `staff@memoireantique.com` / `Staff@1234`
- Customer: `customer@memoireantique.com` / `Customer@1234`

## Run in Eclipse / Tomcat

1. Import `MemoireAntique` as a Maven project or Dynamic Web Project.
2. Use Tomcat 9 or XAMPP Tomcat with `javax.servlet`.
3. Confirm `mysql-connector-j-9.6.0.jar` is inside `src/main/webapp/WEB-INF/lib`.
4. Deploy the project and open `/MemoireAntique/home`.

If Maven is available, run:

```powershell
mvn clean package
```

If Maven is not available, compile with the local Tomcat servlet API, then package/deploy through Eclipse:

```powershell
$files = Get-ChildItem -Recurse -Filter *.java "src\main\java" | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -cp "C:\Users\upash\Desktop\xampp\tomcat\lib\servlet-api.jar" -d "build\classes" $files
```

This workspace also contains a generated deployable WAR at `dist/MemoireAntique.war`.

## Notes for Coursework Report

The schema contains 13 tables, including `penalties` for the required fine/penalty feature. The Java source is separated into Model, DAO, Service, Controller, Filter, and Util packages for MVC evidence. Screenshots should include login, home, shop search/filter, item detail, cart, checkout, customer dashboard, staff inventory, staff orders, admin users, admin reports, and admin penalties.
