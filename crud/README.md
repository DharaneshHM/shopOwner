# ShopOwner — Spring Boot REST API

A simple, production-style Spring Boot 3.5.x REST API project (Java 25 + PostgreSQL + Spring Data JPA)
for managing `Shopowner` records, ready to import directly into **Eclipse**.

---

## 📁 Project Structure

```
ShopOwner/
├── src/main/java/com/example/shopowner/
│   ├── ShopOwnerApplication.java      # Main Spring Boot entry point
│   ├── entity/Shopowner.java          # JPA entity mapped to "shopowner" table
│   ├── repository/ShopownerRepository.java
│   ├── service/ShopownerService.java
│   ├── controller/ShopownerController.java
│   └── config/CorsConfig.java
├── src/main/resources/application.properties
├── src/test/java/...                  # Basic smoke test
├── pom.xml
├── mvnw / mvnw.cmd / .mvn/            # Maven wrapper (no local Maven install needed)
├── .project / .classpath / .settings  # Eclipse project metadata
├── shopdb.sql                         # PostgreSQL database/table setup script
├── ShopOwner_Postman_Collection.json  # Postman collection for API testing
└── README.md
```

---

## ✅ Prerequisites

1. **Java Development Kit (JDK) 25** installed and configured in Eclipse
   (`Window → Preferences → Java → Installed JREs`).
   > If you only have an older JDK available, you can lower `<java.version>` in `pom.xml`
   > and the Eclipse `.classpath` / `.settings` JavaSE version accordingly — the code itself
   > uses no Java-25-specific syntax, so it will compile fine on Java 17+ too.
2. **Eclipse IDE for Enterprise Java and Web Developers** (with built-in Maven/m2e support).
3. **PostgreSQL** installed and running locally (default port `5432`).
4. **Postman** (optional, for testing APIs) — collection provided.

---

## 1️⃣ Set up the PostgreSQL Database

You have two options:

### Option A — Use the provided script
Open `shopdb.sql` in `psql` or **pgAdmin** and run it. It will:
- Create a PostgreSQL role/user `admin` with password `1234` (if it doesn't already exist)
- Create a database named `shopdb` owned by `admin`
- Create the `shopowner` table (optional — Hibernate will also create it automatically)

Using `psql` from the command line:
```bash
psql -U postgres -f shopdb.sql
```

### Option B — Manual setup
```sql
CREATE ROLE admin WITH LOGIN PASSWORD '1234';
CREATE DATABASE shopdb OWNER admin;
```

> 🔑 **If your PostgreSQL username/password are different**, update them in:
> `src/main/resources/application.properties`
> ```properties
> spring.datasource.username=admin
> spring.datasource.password=1234
> ```

The `shopowner` table itself does **not** need to be created manually — Hibernate will
auto-create/update it on startup because `spring.jpa.hibernate.ddl-auto=update`.

---

## 2️⃣ Import the Project into Eclipse

1. Unzip `ShopOwner.zip` to a folder of your choice.
2. Open Eclipse.
3. Go to **File → Import…**
4. Select **Maven → Existing Maven Projects**, click **Next**.
5. Click **Browse…**, select the unzipped `ShopOwner` folder.
6. Ensure `pom.xml` is checked in the projects list.
7. Click **Finish**.
8. Eclipse will download all Maven dependencies automatically (internet connection required
   the first time). Wait for the build to finish (check the bottom-right progress bar).
9. If prompted about Lombok, make sure **Lombok is installed** in Eclipse
   (double‑click `lombok.jar` in your local Maven repo, or download from
   projectlombok.org and run its installer against your Eclipse install),
   then restart Eclipse. This enables `@Data`/`@NoArgsConstructor`/`@AllArgsConstructor` to work in the IDE.

---

## 3️⃣ Run the Project

### Option A — From Eclipse
1. Right-click the project → **Run As → Spring Boot App**
   (or **Run As → Java Application**, selecting `ShopOwnerApplication`).
2. Console output should show:
   ```
   =========================================
    ShopOwner Application Started Successfully
    API Base URL: http://localhost:8080/shopowner
   =========================================
   ```

### Option B — From terminal using the Maven wrapper
```bash
# macOS/Linux
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

The application starts on **http://localhost:8080**.

---

## 4️⃣ REST API Endpoints

Base path: `http://localhost:8080/shopowner`

| Method | Endpoint                | Description                    | Body (JSON)                                                    |
|--------|--------------------------|---------------------------------|------------------------------------------------------------------|
| POST   | `/shopowner/add`         | Create a new shop owner         | `{ "name": "John Doe", "address": "123 Main St" }`               |
| GET    | `/shopowner/all`         | Get all shop owners             | —                                                                 |
| GET    | `/shopowner/{id}`        | Get a shop owner by id          | —                                                                 |
| PUT    | `/shopowner/update`      | Update an existing shop owner   | `{ "id": 1, "name": "John Doe", "address": "New Address" }`      |
| DELETE | `/shopowner/delete/{id}` | Delete a shop owner by id       | —                                                                 |

CORS is enabled for `http://localhost:3000` (e.g. a React frontend), configured both via
`@CrossOrigin` on the controller and globally in `CorsConfig.java`.

---

## 5️⃣ Testing the APIs

### Using Postman
1. Open Postman.
2. Click **Import** → select `ShopOwner_Postman_Collection.json` from the project folder.
3. The collection includes ready-made requests for all 5 endpoints, using the
   `{{baseUrl}}` variable (`http://localhost:8080/shopowner`).
4. Run **Add Shopowner** first to create a record, then try the others.

### Using curl
```bash
# Create
curl -X POST http://localhost:8080/shopowner/add \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","address":"123 Main Street"}'

# Get all
curl http://localhost:8080/shopowner/all

# Get by id
curl http://localhost:8080/shopowner/1

# Update
curl -X PUT http://localhost:8080/shopowner/update \
  -H "Content-Type: application/json" \
  -d '{"id":1,"name":"John Doe Updated","address":"789 New Street"}'

# Delete
curl -X DELETE http://localhost:8080/shopowner/delete/1
```

---

## 🛠 Troubleshooting

| Issue | Solution |
|---|---|
| `Connection to localhost:5432 refused` | Ensure PostgreSQL service is running. |
| `FATAL: password authentication failed for user "admin"` | Update credentials in `application.properties` to match your local PostgreSQL setup, or recreate the `admin` role per `shopdb.sql`. |
| `database "shopdb" does not exist` | Run `shopdb.sql` or create the database manually (see Step 1). |
| Lombok getters/setters show as errors in Eclipse | Install the Lombok Eclipse plugin (see Step 2, point 9) and restart Eclipse. |
| Port 8080 already in use | Change `server.port` in `application.properties`. |
| Java 25 not available in Eclipse | Lower `<java.version>` in `pom.xml` and the JRE_CONTAINER version in `.classpath` to your installed JDK version (e.g. 17 or 21). |

---

## 📦 Tech Stack

- Java 25
- Spring Boot 3.5.0
- Spring Web (REST APIs)
- Spring Data JPA (Hibernate)
- PostgreSQL Driver
- Spring Boot DevTools
- Spring Boot Validation
- Lombok
- Maven (with wrapper — no local Maven install required)

---

## 📄 License
This project is provided as-is for learning/demo purposes.
