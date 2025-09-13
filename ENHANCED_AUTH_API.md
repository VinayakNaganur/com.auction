# Enhanced Authentication API Documentation

This document describes the enhanced authentication system with role management and user profile information.

## Overview

The enhanced authentication system provides detailed role information during login, allowing you to determine if a user is an admin or regular user immediately after authentication.

## Authentication Endpoints

### 1. Enhanced User Login

- **POST** `/api/auth/signin`
- **Description:** Login with enhanced role information
- **Request Body:**

```json
{
  "usernameOrEmail": "admin@example.com",
  "password": "password123"
}
```

- **Response:**

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "id": 1,
  "username": "admin",
  "email": "admin@example.com",
  "roles": ["ROLE_ADMIN", "ROLE_USER"],
  "primaryRole": "ROLE_ADMIN",
  "isAdmin": true,
  "isUser": true,
  "message": "Welcome back, admin! You have admin privileges."
}
```

### 2. Legacy User Login

- **POST** `/api/auth/signin/legacy`
- **Description:** Original login format (backward compatibility)
- **Request Body:** Same as enhanced login
- **Response:** Original JwtResponse format

### 3. User Registration

- **POST** `/api/auth/signup`
- **Description:** Register new user (same as before)
- **Request Body:**

```json
{
  "username": "newuser",
  "email": "newuser@example.com",
  "password": "password123"
}
```

- **Response:** Enhanced LoginResponse format

## User Profile Endpoints

### 4. Get Current User Profile

- **GET** `/api/profile/me`
- **Description:** Get current user's profile and role information
- **Authentication:** Required (USER or ADMIN role)
- **Response:**

```json
{
  "id": 1,
  "username": "admin",
  "email": "admin@example.com",
  "roles": ["ROLE_ADMIN", "ROLE_USER"],
  "primaryRole": "ROLE_ADMIN",
  "admin": true,
  "user": true
}
```

### 5. Get User Role

- **GET** `/api/profile/role`
- **Description:** Get current user's role information only
- **Authentication:** Required (USER or ADMIN role)
- **Response:**

```json
{
  "username": "admin",
  "roles": ["ROLE_ADMIN", "ROLE_USER"],
  "primaryRole": "ROLE_ADMIN",
  "admin": true,
  "user": true
}
```

## Role Management Features

### Role Detection

The system automatically detects and provides role information:

#### **Admin User:**

- `isAdmin: true`
- `isUser: true` (if also has USER role)
- `primaryRole: "ROLE_ADMIN"`
- `message: "Welcome back, [username]! You have admin privileges."`

#### **Regular User:**

- `isAdmin: false`
- `isUser: true`
- `primaryRole: "ROLE_USER"`
- `message: "Welcome back, [username]! You are logged in as a regular user."`

### Helper Methods

The `LoginResponse` class includes helper methods:

- `isAdmin()` - Check if user has admin privileges
- `isUser()` - Check if user has user privileges
- `getPrimaryRole()` - Get the highest priority role

## Example Usage

### 1. Login and Check Role

```bash
# Login
curl -X POST http://localhost:8080/api/auth/signin \
  -H "Content-Type: application/json" \
  -d '{
    "usernameOrEmail": "admin@example.com",
    "password": "password123"
  }'

# Response will include role information
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "id": 1,
  "username": "admin",
  "email": "admin@example.com",
  "roles": ["ROLE_ADMIN", "ROLE_USER"],
  "primaryRole": "ROLE_ADMIN",
  "isAdmin": true,
  "isUser": true,
  "message": "Welcome back, admin! You have admin privileges."
}
```

### 2. Check Current User Profile

```bash
# Get current user profile
curl -X GET http://localhost:8080/api/profile/me \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"

# Response
{
  "id": 1,
  "username": "admin",
  "email": "admin@example.com",
  "roles": ["ROLE_ADMIN", "ROLE_USER"],
  "primaryRole": "ROLE_ADMIN",
  "admin": true,
  "user": true
}
```

### 3. Check User Role Only

```bash
# Get user role
curl -X GET http://localhost:8080/api/profile/role \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"

# Response
{
  "username": "admin",
  "roles": ["ROLE_ADMIN", "ROLE_USER"],
  "primaryRole": "ROLE_ADMIN",
  "admin": true,
  "user": true
}
```

## Frontend Integration

### JavaScript Example

```javascript
// Login function
async function login(usernameOrEmail, password) {
  const response = await fetch("/api/auth/signin", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({
      usernameOrEmail: usernameOrEmail,
      password: password,
    }),
  });

  const data = await response.json();

  if (data.token) {
    // Store token
    localStorage.setItem("token", data.token);

    // Check user role
    if (data.isAdmin) {
      console.log("User is an admin");
      // Redirect to admin dashboard
      window.location.href = "/admin-dashboard";
    } else {
      console.log("User is a regular user");
      // Redirect to user dashboard
      window.location.href = "/user-dashboard";
    }

    // Show welcome message
    alert(data.message);
  }
}

// Check current user role
async function checkUserRole() {
  const token = localStorage.getItem("token");
  const response = await fetch("/api/profile/role", {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  const data = await response.json();

  if (data.admin) {
    console.log("Current user is an admin");
  } else {
    console.log("Current user is a regular user");
  }
}
```

## Role-Based Access Control

### Admin Access

- Can access all admin endpoints (`/api/admin/**`)
- Can access user endpoints (`/api/user-info/**`)
- Can access profile endpoints (`/api/profile/**`)

### User Access

- Can access user endpoints (`/api/user-info/**`)
- Can access profile endpoints (`/api/profile/**`)
- Cannot access admin endpoints (`/api/admin/**`)

## Error Responses

### 400 Bad Request

- Invalid credentials
- Missing required fields
- User not authenticated

### 401 Unauthorized

- Missing or invalid JWT token
- Expired JWT token

### 403 Forbidden

- Insufficient permissions for requested resource

## Security Features

- **JWT Authentication:** All protected endpoints require valid JWT token
- **Role-Based Access:** Different access levels for admin and user roles
- **Automatic Role Detection:** System automatically determines user role
- **Profile Management:** Users can view their own profile information
- **Backward Compatibility:** Legacy login endpoint still available

This enhanced authentication system provides complete role management and user profile information, making it easy to determine user permissions and provide appropriate access to different parts of your application.
