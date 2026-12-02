# MYC0-1

**MYC0-1** is a simple, self-hosted music streaming application for your local music library.

Look at official [myco-1.org](https://www.myco-1.org/) website for more info.

---

## Development

**Requirements:** Docker, Node.js, and Java (Maven wrapper is included).

1. **Start infrastructure**

   Start the database and Nginx reverse proxy:

   ```bash
   docker compose up -d
   ```

2. **Start the backend**

   From the project root, run:

   ```bash
   ./mvnw spring-boot:run
   ```

   Alternatively, run the Spring Boot application directly from your IDE.

3. **Start the frontend**

   ```bash
   cd frontend
   npm install
   npm run dev
   ```

4. **Open the application**

   Navigate to **http://localhost:5000**.

> **Important:** Although the frontend runs on port `5173` and the backend on port `8080`, always access the application through port `5000`. Nginx acts as a reverse proxy, routing requests similarly to the future production setup. This is required for session-based authentication to work correctly.

---

Made with ❤️ by [Domza64](https://www.domza.xyz).
