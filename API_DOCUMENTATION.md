# JWT Authentication API Documentation

This Spring Boot application provides JWT-based authentication with the following features:

## Features

- User registration and login
- JWT token generation and validation
- Role-based access control (USER, ADMIN)
- Password encryption using BCrypt
- Support for both username and email login

## API Endpoints

### Authentication Endpoints

#### 1. User Registration

- **POST** `/api/auth/signup`
- **Request Body:**

```json
{
  "username": "vinayak123",
  "email": "vinayak@gmail.com",
  "password": "password123"
}
```

- **Response:**

```json
{
  "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tokenType": "Bearer",
  "id": 1,
  "username": "vinayak123",
  "email": "vinayak@gmail.com",
  "roles": ["ROLE_USER"]
}
```

#### 2. User Login

- **POST** `/api/auth/signin`
- **Request Body:**

```json
{
  "usernameOrEmail": "vinayak@gmail.com",
  "password": "password123"
}
```

- **Response:**

```json
{
  "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tokenType": "Bearer",
  "id": 1,
  "username": "vinayak123",
  "email": "vinayak@gmail.com",
  "roles": ["ROLE_USER"]
}
```

### Protected Endpoints

#### 3. User Content (Requires USER or ADMIN role)

- **GET** `/api/test/user`
- **Headers:** `Authorization: Bearer <token>`
- **Response:** `"User Content."`

#### 4. Admin Content (Requires ADMIN role)

- **GET** `/api/test/admin`
- **Headers:** `Authorization: Bearer <token>`
- **Response:** `"Admin Board."`

## JWT Token Details

- **Algorithm:** HS256
- **Expiration:** 24 hours (86400000 ms)
- **Secret Key:** Configured in `application.properties`
- **Token Structure:**
  - `sub`: Username or email
  - `roles`: Array of user roles
  - `iat`: Issued at timestamp
  - `exp`: Expiration timestamp

## Database

- **Type:** H2 In-Memory Database
- **Console:** Available at `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:testdb`
- **Username:** `sa`
- **Password:** `password`

## Running the Application

1. Start the application:

```bash
mvn spring-boot:run
```

2. The application will be available at `http://localhost:8080`

## Testing the API

### 1. Register a new user:

```bash
curl -X POST http://localhost:8080/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "username": "vinayak123",
    "email": "vinayak@gmail.com",
    "password": "password123"
  }'
```

### 2. Login with username or email:

```bash
curl -X POST http://localhost:8080/api/auth/signin \
  -H "Content-Type: application/json" \
  -d '{
    "usernameOrEmail": "vinayak@gmail.com",
    "password": "password123"
  }'
```

### 3. Access protected endpoint:

```bash
curl -X GET http://localhost:8080/api/test/user \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## Security Features

- Passwords are encrypted using BCrypt
- JWT tokens are validated on every request
- Role-based access control
- CORS enabled for cross-origin requests
- Stateless authentication (no server-side sessions)

## Error Responses

- **400 Bad Request:** Invalid input data or authentication failure
- **401 Unauthorized:** Invalid or expired JWT token
- **403 Forbidden:** Insufficient permissions for the requested resource
