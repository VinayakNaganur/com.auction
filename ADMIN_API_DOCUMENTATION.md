# Admin API Documentation

This document describes the admin API endpoints for managing user information and status approval.

## Overview

The Admin API provides endpoints for administrators to view all registered user information and manage their approval status. All endpoints require ADMIN role authentication.

## Authentication

All Admin API endpoints require a valid JWT token with ADMIN role in the Authorization header:

```
Authorization: Bearer <your_jwt_token>
```

## API Endpoints

### 1. Get All Users

- **GET** `/api/admin/users`
- **Description:** Retrieve all registered user information
- **Authentication:** Required (ADMIN role only)
- **Response:**

```json
[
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
    "status": true,
    "username": "johndoe",
    "email": "john@example.com",
    "roles": "ROLE_USER",
    "createdAt": "2024-01-15 10:30:00"
  }
]
```

### 2. Get User by ID

- **GET** `/api/admin/users/{id}`
- **Description:** Retrieve specific user information by ID
- **Authentication:** Required (ADMIN role only)
- **Path Parameters:**
  - `id` - User information ID
- **Response:** Same as Get All Users (single object)

### 3. Update User Status

- **PUT** `/api/admin/users/{id}/status`
- **Description:** Approve or reject user information
- **Authentication:** Required (ADMIN role only)
- **Path Parameters:**
  - `id` - User information ID
- **Request Body:**

```json
{
  "status": true
}
```

- **Response:** Updated user information object

### 4. Get Pending Users

- **GET** `/api/admin/users/pending`
- **Description:** Retrieve all users with pending status (status = false)
- **Authentication:** Required (ADMIN role only)
- **Response:** Array of user information objects with status = false

### 5. Get Approved Users

- **GET** `/api/admin/users/approved`
- **Description:** Retrieve all users with approved status (status = true)
- **Authentication:** Required (ADMIN role only)
- **Response:** Array of user information objects with status = true

### 6. Get Admin Statistics

- **GET** `/api/admin/stats`
- **Description:** Get summary statistics for admin dashboard
- **Authentication:** Required (ADMIN role only)
- **Response:**

```json
{
  "totalUsers": 25,
  "pendingUsers": 8,
  "approvedUsers": 17
}
```

## Status Management

### Status Values

- `true` - User information is approved
- `false` - User information is pending approval (default)

### Status Workflow

1. User registers and creates user information
2. User information is created with `status = false` (pending)
3. Admin reviews user information
4. Admin approves (`status = true`) or rejects (`status = false`)

## Error Responses

### 400 Bad Request

- Invalid input data
- User information not found
- Business logic errors

### 401 Unauthorized

- Missing or invalid JWT token
- Expired JWT token

### 403 Forbidden

- Insufficient permissions (not ADMIN role)

## Example Usage

### 1. Login as Admin and Get All Users

```bash
# Step 1: Login as admin user
curl -X POST http://localhost:8080/api/auth/signin \
  -H "Content-Type: application/json" \
  -d '{
    "usernameOrEmail": "admin@example.com",
    "password": "adminpassword"
  }'

# Step 2: Get all users (use token from step 1)
curl -X GET http://localhost:8080/api/admin/users \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### 2. Get Pending Users

```bash
curl -X GET http://localhost:8080/api/admin/users/pending \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### 3. Approve a User

```bash
curl -X PUT http://localhost:8080/api/admin/users/1/status \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "status": true
  }'
```

### 4. Reject a User

```bash
curl -X PUT http://localhost:8080/api/admin/users/1/status \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "status": false
  }'
```

### 5. Get Admin Statistics

```bash
curl -X GET http://localhost:8080/api/admin/stats \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## Database Schema Updates

The `user_information` table now includes a status field:

```sql
ALTER TABLE user_information ADD COLUMN status BOOLEAN DEFAULT FALSE;
```

## Security Features

- **Admin Role Required:** All endpoints require ADMIN role
- **JWT Authentication:** All requests must include valid JWT token
- **User Isolation:** Admins can view all user information
- **Status Management:** Only admins can approve/reject user information
- **Audit Trail:** Status changes are tracked in the database

## Complete Admin Workflow

1. **User Registration:** User registers and creates user information (status = false)
2. **Admin Review:** Admin views all pending users via `/api/admin/users/pending`
3. **Admin Decision:** Admin approves or rejects user via `/api/admin/users/{id}/status`
4. **Status Tracking:** Admin can view statistics via `/api/admin/stats`
5. **User Management:** Admin can view all users, approved users, or specific user details

This admin system provides complete control over user information approval and management.
