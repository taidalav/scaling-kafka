# Auto Parts Management System

A Spring Boot 4 microservice application for managing vehicle auto parts with PostgreSQL, Elasticsearch, and Kafka integration.

## Features

- **REST APIs**: Full CRUD operations for auto parts
- **Predictive Search**: Elasticsearch-based autocomplete for auto part names
- **Bulk Import**: Kafka consumer for handling bulk auto parts writing
- **PostgreSQL**: Primary database for structured data storage
- **Docker Support**: Complete Docker Compose setup

## Tech Stack

- **Spring Boot 4.2.0**
- **Kotlin 2.1.0**
- **Java 21** (required for Spring Boot 4.2.0)
- **PostgreSQL 15**
- **Elasticsearch 8.11.0**
- **Apache Kafka 7.5.0**
- **Docker & Docker Compose**

## Project Structure

```
autosparts/
├── src/main/kotlin/com/autosparts/
│   ├── AutospartsApplication.kt      # Main application class
│   ├── config/                       # Configuration classes
│   ├── controller/                   # REST API controllers
│   │   └── AutoPartController.kt
│   ├── entity/                       # JPA entities
│   │   └── AutoPart.kt
│   ├── repository/                   # JPA and Elasticsearch repositories
│   │   ├── AutoPartRepository.kt
│   │   └── AutoPartElasticRepository.kt
│   ├── service/                      # Business logic
│   │   ├── AutoPartService.kt
│   │   └── AutoPartServiceImpl.kt
│   ├── consumer/                     # Kafka consumers
│   └── producer/                     # Kafka producers
│       └── AutoPartProducer.kt
├── src/main/resources/
│   └── application.yml
├── Dockerfile
├── docker-compose.yml
└── build.gradle.kts
```

## API Endpoints

### Auto Parts Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/autoparts` | Create a single auto part |
| POST | `/api/v1/autoparts/bulk` | Create multiple auto parts |
| GET | `/api/v1/autoparts` | Get all auto parts (paginated) |
| GET | `/api/v1/autoparts/{id}` | Get auto part by ID |
| PUT | `/api/v1/autoparts/{id}` | Update auto part |
| DELETE | `/api/v1/autoparts/{id}` | Delete auto part |

### Search APIs

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/autoparts/search/name?name={name}` | Search by exact name |
| GET | `/api/v1/autoparts/search/partial?name={name}` | Search by partial name (predictive) |
| GET | `/api/v1/autoparts/search/category?category={category}` | Search by category |
| GET | `/api/v1/autoparts/search/vehicle-make?vehicleMake={make}` | Search by vehicle make |

## AutoPart Entity Fields

- `id`: Long - Auto-generated ID
- `name`: String - Auto part name
- `partNumber`: String - Part number/SKU
- `vehicleMake`: String - Vehicle manufacturer (e.g., Toyota, Ford)
- `vehicleModel`: String - Vehicle model
- `year`: Int - Year of vehicle
- `category`: String - Part category (e.g., Brakes, Engine, Suspension)
- `price`: Double - Price of the part
- `quantity`: Int - Available stock quantity

## Running with Docker Compose

### Prerequisites

- Docker Desktop or Docker Engine
- Docker Compose
- At least 4GB RAM allocated to Docker

### Start All Services

```bash
cd autosparts
docker-compose up -d
```

This will start:
- PostgreSQL on port 5432
- Elasticsearch on port 9200
- Kafka on port 9092
- Zookeeper on port 2181
- Auto Parts API on port 8080

### Stop Services

```bash
docker-compose down
```

### Stop and Remove Volumes

```bash
docker-compose down -v
```

## Running Locally (Development)

### Prerequisites

- Java 21
- Gradle 8.5+
- PostgreSQL 15
- Elasticsearch 8.x
- Kafka (optional for development)

### Build the Project

```bash
./gradlew clean build
```

### Run the Application

```bash
./gradlew bootRun
```

### Create Kafka Topic (for bulk import)

```bash
kafka-topics --create --topic auto-parts-bulk --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
```

## Testing the APIs

### Create a Single Auto Part

```bash
curl -X POST http://localhost:8080/api/v1/autoparts \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Brake Pad Set",
    "partNumber": "BP-2024-001",
    "vehicleMake": "Toyota",
    "vehicleModel": "Camry",
    "year": 2023,
    "category": "Brakes",
    "price": 89.99,
    "quantity": 50
  }'
```

### Predictive Search

```bash
curl -X GET "http://localhost:8080/api/v1/autoparts/search/partial?name=brake"
```

### Bulk Import via Kafka

```bash
curl -X POST http://localhost:8080/api/v1/autoparts/bulk \
  -H "Content-Type: application/json" \
  -d '[
    {
      "name": "Oil Filter",
      "partNumber": "OF-2024-001",
      "vehicleMake": "Honda",
      "vehicleModel": "Civic",
      "year": 2022,
      "category": "Engine",
      "price": 15.99,
      "quantity": 100
    },
    {
      "name": "Air Filter",
      "partNumber": "AF-2024-001",
      "vehicleMake": "Honda",
      "vehicleModel": "Civic",
      "year": 2022,
      "category": "Engine",
      "price": 22.99,
      "quantity": 75
    }
  ]'
```

## Docker Compose Services

| Service | Port | Description |
|---------|------|-------------|
| PostgreSQL | 5432 | Database server |
| Elasticsearch | 9200 | Search and autocomplete |
| Kafka | 9092 | Message broker |
| Zookeeper | 2181 | Kafka coordination |
| Auto Parts API | 8080 | Main application |

## Development Notes

- The application uses `ddl-auto: update` for PostgreSQL, which will automatically create tables on startup
- Elasticsearch index is automatically created when the first document is saved
- Kafka consumer group is `autosparts-consumer-group`
- All environment variables have sensible defaults for local development

## Production Deployment

For production, update the following:
- Change database credentials in `application.yml`
- Configure proper Elasticsearch cluster settings
- Set up Kafka with proper replication factors
- Use environment variables for sensitive data
- Enable Elasticsearch security features
