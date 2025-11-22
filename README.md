# GraphQL TP - Student & Center Management System

A Spring Boot application demonstrating GraphQL implementation for managing educational centers and students. This project showcases modern API development using GraphQL as an alternative to traditional REST APIs.

## 📋 Overview

This project is a GraphQL-based API that manages relationships between educational centers and students. It demonstrates how to build a flexible, efficient API using GraphQL's powerful query language, allowing clients to request exactly the data they need.

## 🚀 Technologies Used

- **Java 21** - Programming language
- **Spring Boot 3.5.7** - Application framework
- **Spring GraphQL** - GraphQL integration for Spring
- **Spring Data JPA** - Data access layer
- **H2 Database** - In-memory database
- **Lombok** - Reduce boilerplate code
- **Maven** - Build and dependency management

## 📁 Project Structure

```
src/
├── main/
│   ├── java/org/project/graphql_tp/
│   │   ├── TpGraphQlApplication.java      # Main application entry point
│   │   ├── Controllers/
│   │   │   └── EtudiantCentreController.java  # GraphQL resolver
│   │   ├── dtos/
│   │   │   ├── CentreDTO.java             # Centre data transfer object
│   │   │   └── EtudiantDTO.java           # Etudiant data transfer object
│   │   ├── mappers/
│   │   │   └── DtoToEtudiant.java         # DTO to Entity mapper
│   │   ├── models/
│   │   │   ├── Centre.java                # Centre entity
│   │   │   ├── Etudiant.java              # Etudiant entity
│   │   │   └── Genre.java                 # Gender enum
│   │   ├── repositories/
│   │   │   ├── CentreRepository.java      # Centre data access
│   │   │   └── EtudiantRepository.java    # Etudiant data access
│   │   └── Services/
│   │       ├── CentreService.java         # Centre business logic
│   │       └── EtudiantService.java       # Etudiant business logic
│   └── resources/
│       ├── application.properties          # Application configuration
│       └── graphql/
│           └── schema.graphqls            # GraphQL schema definition
```

## 🎯 Features

### Entities

#### Centre (Educational Center)
- `id` - Unique identifier
- `nom` - Center name
- `adresse` - Center address
- `listEtudiants` - List of students enrolled

#### Etudiant (Student)
- `id` - Unique identifier
- `nom` - Last name
- `prenom` - First name
- `genre` - Gender (Homme/Femme)
- `centre` - Associated center

### GraphQL Operations

#### Queries
- `getAllEtudiants` - Retrieve all students
- `getEtudiantById(id: Float)` - Get a specific student by ID
- `getAllCentres` - Retrieve all centers
- `getCentreById(id: Float)` - Get a specific center by ID

#### Mutations
- `addEtudiant(etudiantDTO: EtudiantDTO)` - Create a new student
- `updateEtudiant(id: Float, etudiantDTO: EtudiantDTO)` - Update an existing student
- `suppEtudiant(id: Float)` - Delete a student

## 🛠️ Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.6+
- Git (for cloning the repository)

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd GraphQL_TP
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📝 Usage

### Accessing GraphiQL Interface

Once the application is running, access the GraphiQL playground at:
```
http://localhost:8080/graphiql
```

### H2 Database Console

Access the H2 in-memory database console at:
```
http://localhost:8080/h2-console
```

**Connection Details:**
- JDBC URL: `jdbc:h2:mem:centredb`
- Username: `12`
- Password: *(leave empty)*

### Example Queries

#### Get All Students
```graphql
query {
  getAllEtudiants {
    id
    nom
    prenom
    genre
    centre {
      nom
      adresse
    }
  }
}
```

#### Get Student by ID
```graphql
query {
  getEtudiantById(id: 1) {
    nom
    prenom
    genre
    centre {
      nom
    }
  }
}
```

#### Get All Centers with Students
```graphql
query {
  getAllCentres {
    id
    nom
    adresse
    listEtudiants {
      nom
      prenom
    }
  }
}
```

### Example Mutations

#### Add a New Student
```graphql
mutation {
  addEtudiant(etudiantDTO: {
    nom: "Bennani"
    prenom: "Sara"
    genre: "Femme"
    centreId: 1
  }) {
    id
    nom
    prenom
    genre
    centre {
      nom
    }
  }
}
```

#### Update a Student
```graphql
mutation {
  updateEtudiant(id: 1, etudiantDTO: {
    nom: "Alami"
    prenom: "Hamid"
    genre: "Homme"
    centreId: 1
  }) {
    id
    nom
    prenom
  }
}
```

#### Delete a Student
```graphql
mutation {
  suppEtudiant(id: 1)
}
```

## 🗄️ Initial Data

The application automatically seeds the database with sample data on startup:

- **Centre A**
  - Address: Maarif
  - Student: Hamid Alami (Homme)

## ⚙️ Configuration

The application configuration can be found in `src/main/resources/application.properties`:

```properties
spring.application.name=GraphQL_TP
spring.h2.console.enabled=true
spring.datasource.username=12
spring.datasource.password=
spring.datasource.url=jdbc:h2:mem:centredb
spring.graphql.graphiql.enabled=true
spring.graphql.websocket.path=/graphql
```

## 🔧 Development

### Building the Project
```bash
mvn clean package
```

### Running Tests
```bash
mvn test
```

### Running in Development Mode
```bash
mvn spring-boot:run
```

## 📚 GraphQL Schema

The complete GraphQL schema is defined in `src/main/resources/graphql/schema.graphqls` and includes:
- Type definitions for Etudiant and Centre
- Input types for mutations
- Query and Mutation operations
- Genre enum (Homme, Femme)

## 🤝 Contributing

This is an educational project. Feel free to fork and experiment!

## 📄 License

This project is for educational purposes as part of Architecture d'Entreprise coursework.

## 👨‍💻 Author

Created as part of the GraphQL practical work (TP) at university.

---

**Note:** This application uses an in-memory H2 database, so all data will be lost when the application stops. For production use, configure a persistent database.

