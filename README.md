# MYC0-1

**MYC0-1** is a simple, self-hosted music streaming application for your local music library.

Look at official [myco-1.org](https://www.myco-1.org/) website for more info.

---

## Development

**Requirements:** Docker, Node.js, and Java (Maven wrapper is included).

### Running the app

1. **Setup**

   Create `.env` file, at minimum you need 'PROD=dev' in it.

2. **Start infrastructure**

   Start the database and Nginx reverse proxy:

   ```bash
   docker compose up -d
   ```

3. **Start the backend**

   From the project root, run:

   ```bash
   ./mvnw spring-boot:run
   ```

   Alternatively, run the Spring Boot application directly from your IDE.

4. **Start the frontend**

   ```bash
   cd frontend
   npm install
   npm run dev
   ```

5. **Open the application**

   Navigate to **http://localhost:5000**.

> **Important:** Although the frontend runs on port `5173` and the backend on port `8080`, always access the application through port `5000`. Nginx acts as a reverse proxy, routing requests similarly to the future production setup. This is required for session-based authentication to work correctly.

### Running the tests

Just run `./mvnw test`, but before running it make sure that database from docker-compose.yaml is running.

---

## Running the app (production)

> Not available yet!

If you want to run it in 'prod' you must clone the repo, run `./build.sh` script to build the image locally. Then you can adjust and run this docker compose.

```yaml
services:
  myco:
    image: 'ghcr.io/domza64/myco:v1.0.0' # Not available yet!
    ports:
      - '5000:8080'
    environment:
      - DATABASE_URL=jdbc:postgresql://db:5432/${DATABASE_NAME:-myco_db}
      - DATABASE_USER=${DATABASE_USER}
      - DATABASE_PASSWORD=${DATABASE_PASSWORD}
      - PROFILE=prod
    volumes:
      - /your-music-folder:/app/music
    networks:
      - myco_network
  db:
    image: postgres:18.6
    restart: unless-stopped
    # set shared memory limit when using docker compose
    shm_size: 128mb
    volumes:
      - myco_postgres_data:/var/lib/postgresql
    environment:
      POSTGRES_DB: ${DATABASE_NAME:-myco_db}
      POSTGRES_USER: ${DATABASE_USER}
      POSTGRES_PASSWORD: ${DATABASE_PASSWORD}
    networks:
      - myco_network

networks:
  myco_network:

volumes:
  myco_postgres_data:
```

Made with ❤️ by [Domza64](https://www.domza.xyz).
