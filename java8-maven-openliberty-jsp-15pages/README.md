# Java 8 + Maven + Open Liberty + JSP 2.3 - 15 JSP Portal

## Purpose

This is a larger training project with 15 JSP pages. It is intentionally based on Java 8 / Java EE 8 so it can be used as a migration baseline for later Java 21 modernization.

## Technology

- Java 8
- Maven
- Open Liberty
- Java EE 8
- JSP 2.3
- Servlet 4.0
- JSTL 1.2
- `javax.*`
- WAR

Open Liberty's `jsp-2.3` feature supports Java SE 8 and enables EL 3.0 and the required Servlet support.

## JSP pages

1. `login.jsp`
2. `home.jsp`
3. `employees.jsp`
4. `employee-details.jsp`
5. `departments.jsp`
6. `department-details.jsp`
7. `projects.jsp`
8. `project-details.jsp`
9. `reports.jsp`
10. `employee-report.jsp`
11. `profile.jsp`
12. `settings.jsp`
13. `help.jsp`
14. `about.jsp`
15. `index.jsp`

The project also has reusable JSP fragments:

- `header.jspf`
- `footer.jspf`

## Project structure

```text
java8-maven-openliberty-jsp-15pages/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/example/web/PortalServlet.java
        ├── liberty/
        │   └── config/
        │       └── server.xml
        └── webapp/
            ├── index.jsp
            ├── login.jsp
            ├── home.jsp
            ├── employees.jsp
            ├── employee-details.jsp
            ├── departments.jsp
            ├── department-details.jsp
            ├── projects.jsp
            ├── project-details.jsp
            ├── reports.jsp
            ├── employee-report.jsp
            ├── profile.jsp
            ├── settings.jsp
            ├── help.jsp
            ├── about.jsp
            ├── header.jspf
            ├── footer.jspf
            └── WEB-INF/web.xml
```

## Prerequisites

Install JDK 8 and Maven.

Check:

```powershell
java -version
mvn -version
```

Both should use Java 8.

## Build

From the project root:

```powershell
mvn clean package
```

The WAR will be created at:

```text
target/java8-maven-openliberty-jsp-15pages.war
```

## Run with Open Liberty

Run:

```powershell
mvn liberty:dev
```

Open:

```text
http://localhost:9080/java8-maven-openliberty-jsp-15pages/
```

The Open Liberty Maven plugin manages the Liberty runtime and runs the application in dev mode.

## Application flow

```text
Browser
   |
   v
login.jsp
   |
   v
home.jsp
   |
   +--> employees.jsp
   |       |
   |       +--> employee-details.jsp
   |
   +--> departments.jsp
   |       |
   |       +--> department-details.jsp
   |
   +--> projects.jsp
   |       |
   |       +--> project-details.jsp
   |
   +--> reports.jsp
   |       |
   |       +--> employee-report.jsp
   |
   +--> profile.jsp
   +--> settings.jsp
   +--> help.jsp
   +--> about.jsp
```

## Why JSP 2.3?

The `server.xml` explicitly enables:

```xml
<featureManager>
    <feature>jsp-2.3</feature>
</featureManager>
```

This is the minor/feature version requested for the Java 8 baseline. Open Liberty documents `jsp-2.3` as a supported feature for Java SE 8.

## Why JSTL?

The project includes JSTL 1.2 so the application is ready for common JSP tags such as:

```jsp
<c:forEach>
<c:if>
<c:choose>
```

The sample pages are intentionally simple, but the dependency is included for migration practice.

## Migration baseline

Current:

```text
Java 8
   |
Java EE 8
   |
JSP 2.3
   |
Servlet 4.0
   |
javax.*
```

Potential modernization:

```text
Java 21
   |
Jakarta EE
   |
Jakarta Server Pages
   |
Jakarta Servlet
   |
jakarta.*
```

This gives you enough JSP pages to practice finding and updating JSP tag libraries, Java imports, deployment descriptors, dependencies and Liberty features during a migration.

## Stop the server

Press `Ctrl+C` in the `mvn liberty:dev` terminal.

Or:

```powershell
mvn liberty:stop
```

## Troubleshooting

### Java version is wrong

Make sure `JAVA_HOME` points to JDK 8 and reopen the terminal.

### Port 9080 is busy

Change `httpPort="9080"` in `src/main/liberty/config/server.xml` to another free port, such as `9081`.

Then open:

```text
http://localhost:9081/java8-maven-openliberty-jsp-15pages/
```

### Clean build

```powershell
mvn liberty:stop
mvn clean
mvn package
mvn liberty:dev
```
