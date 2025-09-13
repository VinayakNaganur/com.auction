# User Information API Documentation

This document describes the authenticated User Information API endpoints that allow users to manage their personal information.

## Overview

The User Information API provides CRUD operations for managing user profile information. All endpoints require authentication via JWT token.

## Authentication

All User Information endpoints require a valid JWT token in the Authorization header:

```
Authorization: Bearer <your_jwt_token>
```

## API Endpoints

### 1. Create User Information

- **POST** `/api/user-info`
- **Description:** Create user information for the authenticated user
- **Authentication:** Required (USER or ADMIN role)
- **Request Body:**

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "+1234567890",
  "address": "123 Main Street",
  "city": "New York",
  "state": "NY",
  "postalCode": "10001",
  "country": "USA",
  "bio": "Software developer with 5 years of experience",
  "profilePictureUrl": "https://example.com/profile.jpg"
}
```

- **Response (Success):**

```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "+1234567890",
  "address": "123 Main Street",
  "city": "New York",
  "state": "NY",
  "postalCode": "10001",
  "country": "USA",
  "bio": "Software developer with 5 years of experience",
  "profilePictureUrl": "https://example.com/profile.jpg",
  "username": "johndoe",
  "email": "john@example.com"
}
```

- **Response (Error):**

```json
{
  "success": false,
  "message": "User information already exists. Use update instead."
}
```

### 2. Get User Information

- **GET** `/api/user-info`
- **Description:** Retrieve user information for the authenticated user
- **Authentication:** Required (USER or ADMIN role)
- **Response (Success):**

```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "+1234567890",
  "address": "123 Main Street",
  "city": "New York",
  "state": "NY",
  "postalCode": "10001",
  "country": "USA",
  "bio": "Software developer with 5 years of experience",
  "profilePictureUrl": "https://example.com/profile.jpg",
  "username": "johndoe",
  "email": "john@example.com"
}
```

- **Response (Error):**

```json
{
  "success": false,
  "message": "User information not found"
}
```

### 3. Update User Information

- **PUT** `/api/user-info`
- **Description:** Update user information for the authenticated user
- **Authentication:** Required (USER or ADMIN role)
- **Request Body:** Same as Create User Information
- **Response:** Same as Get User Information

### 4. Delete User Information

- **DELETE** `/api/user-info`
- **Description:** Delete user information for the authenticated user
- **Authentication:** Required (USER or ADMIN role)
- **Response (Success):**

```json
{
  "success": true,
  "message": "User information deleted successfully"
}
```

### 5. Check if User Information Exists

- **GET** `/api/user-info/exists`
- **Description:** Check if user information exists for the authenticated user
- **Authentication:** Required (USER or ADMIN role)
- **Response:**

```json
{
  "success": true,
  "message": "User information exists: true"
}
```

## Field Validation

### Required Fields

- `firstName` - Must not be blank, max 100 characters
- `lastName` - Must not be blank, max 100 characters

### Optional Fields

- `phoneNumber` - Must match pattern `^[+]?[0-9\\s\\-()]{10,20}$`, max 20 characters
- `address` - Max 500 characters
- `city` - Max 100 characters
- `state` - Max 100 characters
- `postalCode` - Must match pattern `^[0-9]{5,10}$`, max 20 characters
- `country` - Max 100 characters
- `bio` - Max 1000 characters
- `profilePictureUrl` - Max 200 characters

## Error Responses

### 400 Bad Request

- Invalid input data
- Validation errors
- Business logic errors (e.g., user information already exists)

### 401 Unauthorized

- Missing or invalid JWT token
- Expired JWT token

### 403 Forbidden

- Insufficient permissions (not USER or ADMIN role)

## Example Usage

### 1. Register a user and create user information

```bash
# Step 1: Register user
curl -X POST http://localhost:8080/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "username": "johndoe",
    "email": "john@example.com",
    "password": "password123"
  }'

# Step 2: Login to get JWT token
curl -X POST http://localhost:8080/api/auth/signin \
  -H "Content-Type: application/json" \
  -d '{
    "usernameOrEmail": "john@example.com",
    "password": "password123"
  }'

# Step 3: Create user information (use token from step 2)
curl -X POST http://localhost:8080/api/user-info \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "phoneNumber": "+1234567890",
    "address": "123 Main Street",
    "city": "New York",
    "state": "NY",
    "postalCode": "10001",
    "country": "USA",
    "bio": "Software developer with 5 years of experience"
  }'
```

### 2. Get user information

```bash
curl -X GET http://localhost:8080/api/user-info \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### 3. Update user information

```bash
curl -X PUT http://localhost:8080/api/user-info \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "firstName": "John",
    "lastName": "Smith",
    "phoneNumber": "+1987654321",
    "address": "456 Oak Avenue",
    "city": "Los Angeles",
    "state": "CA",
    "postalCode": "90210",
    "country": "USA",
    "bio": "Senior software developer with 8 years of experience"
  }'
```

## Database Schema

The `user_information` table has the following structure:

```sql
CREATE TABLE user_information (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(20),
    address VARCHAR(500),
    city VARCHAR(100),
    state VARCHAR(100),
    postal_code VARCHAR(20),
    country VARCHAR(100),
    bio VARCHAR(1000),
    profile_picture_url VARCHAR(200),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
```

## Security Features

- **JWT Authentication:** All endpoints require valid JWT token
- **User Isolation:** Users can only access their own information
- **Role-based Access:** Requires USER or ADMIN role
- **Input Validation:** Comprehensive validation on all input fields
- **SQL Injection Protection:** Using JPA/Hibernate parameterized queries
