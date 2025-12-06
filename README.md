# TP Service GraphQL avec Spring Boot

## Description
This project demonstrates a GraphQL service built with Spring Boot for managing bank accounts (Comptes). It provides a GraphQL API to query and mutate account data stored in an H2 in-memory database.

## Technologies Used
- **Spring Boot 3.2.0**
- **Spring GraphQL**
- **Spring Data JPA**
- **H2 Database**
- **Lombok**
- **GraphiQL** (Web UI for testing GraphQL queries)

## Features
- Query all accounts
- Query account by ID
- Create new accounts
- Calculate total balance statistics
- GraphQL introspection support

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Installation & Running

1. Clone the repository
2. Navigate to the project directory:
```bash
cd graph
```

3. Build the project:
```bash
mvn clean install
```

4. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8082`

## Endpoints

- **GraphQL API**: `http://localhost:8082/graphql`
- **GraphiQL UI**: `http://localhost:8082/graphiql.html`
- **H2 Console**: `http://localhost:8082/h2-console`

## GraphQL Schema

### Queries
```graphql
# Get all accounts
allComptes: [Compte]

# Get account by ID
compteById(id: ID): Compte

# Get total balance statistics
totalSolde: SoldeStats
```

### Mutations
```graphql
# Create a new account
saveCompte(compte: CompteRequest): Compte
```

### Types
```graphql
type Compte {
    id: ID
    solde: Float
    dateCreation: String
    type: TypeCompte
}

input CompteRequest {
    solde: Float
    dateCreation: String
    type: TypeCompte
}

enum TypeCompte {
    COURANT
    EPARGNE
}

type SoldeStats {
    count: Int
    sum: Float
    average: Float
}
```

## Screenshots

### 1. GraphiQL Interface
![GraphiQL Interface](Screen/1.png)

### 2. Query All Accounts
![Query All Accounts](Screen/2.png)

### 3. Query Account by ID
![Query Account by ID](Screen/3.png)

### 4. Create Account Mutation
![Create Account](Screen/4.png)

### 5. Balance Statistics Query
![Balance Statistics](Screen/5.png)

## Example Queries

### Query all accounts
```graphql
{
  allComptes {
    id
    solde
    type
    dateCreation
  }
}
```

### Query account by ID
```graphql
{
  compteById(id: 1) {
    id
    solde
    type
    dateCreation
  }
}
```

### Create new account
```graphql
mutation {
  saveCompte(compte: {
    solde: 5000.0
    dateCreation: "2024-01-15"
    type: COURANT
  }) {
    id
    solde
    type
    dateCreation
  }
}
```

### Get balance statistics
```graphql
{
  totalSolde {
    count
    sum
    average
  }
}
```

## Database Configuration

The application uses an H2 in-memory database with the following configuration:
- **URL**: `jdbc:h2:mem:banque`
- **Username**: `sa`
- **Password**: *(empty)*

## Author
salaheks