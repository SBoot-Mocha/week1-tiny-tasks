# TinyTasks - Crudzaso Week 1

A modern fullstack Todo application built with Spring Boot and React, featuring a beautiful gradient UI and complete CRUD operations.

## 🚀 Project Overview

TinyTasks is a microapplication demonstrating fundamental CRUD operations with a clean architecture. The project consists of:

- **Backend**: RESTful API built with Spring Boot 3.4.11 and Java 21
- **Frontend**: Modern React 19 UI with Vite, Tailwind CSS, and gradient design

## 📋 Features

- ✅ Create new tasks with validation (minimum 3 characters)
- ✅ Toggle task completion status
- ✅ Delete tasks
- ✅ View all tasks with real-time stats
- ✅ Beautiful gradient UI with animations
- ✅ Error handling and user feedback
- ✅ Responsive design

## 🛠️ Technologies

### Backend
- **Java 21**
- **Spring Boot 3.4.11**
- **Spring Web** - RESTful API
- **Maven** - Dependency management

### Frontend
- **React 19.2.0**
- **Vite 7.1.7** - Build tool
- **Tailwind CSS 3.4.14** - Styling
- **ESLint** - Code quality

## 📁 Project Structure

```
week1/
├── backend/
│   └── tinytasks/
│       ├── src/
│       │   └── main/
│       │       └── java/com/crudzaso/tinytasks/
│       │           ├── TinytasksApplication.java
│       │           ├── config/
│       │           │   └── WebConfig.java
│       │           ├── controller/
│       │           │   └── TodoController.java
│       │           ├── model/
│       │           │   └── Todo.java
│       │           ├── repository/
│       │           │   └── TodoRepository.java
│       │           └── service/
│       │               └── TodoService.java
│       └── pom.xml
└── frontend-react/
    ├── src/
    │   ├── App.jsx
    │   ├── main.jsx
    │   └── index.css
    ├── package.json
    └── vite.config.js
```

## 🚦 Getting Started

### Prerequisites

- **Java 21** or higher
- **Node.js 20.19.0** or **22.12.0** or higher
- **Maven** (included via wrapper)

### Backend Setup

1. Navigate to the backend directory:
```bash
cd backend/tinytasks
```

2. Run the application:
```bash
# On Unix/macOS
./mvnw spring-boot:run

# On Windows
mvnw.cmd spring-boot:run
```

The backend API will start on `http://localhost:8081`

### Frontend Setup

1. Navigate to the frontend directory:
```bash
cd frontend-react
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm run dev
```

The frontend will start on `http://localhost:5173`

## 🔌 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/todos` | Get all todos |
| `POST` | `/api/todos` | Create a new todo |
| `PUT` | `/api/todos/{id}/toggle` | Toggle todo completion |
| `DELETE` | `/api/todos/{id}` | Delete a todo |

### Request/Response Examples

**Create Todo:**
```json
POST /api/todos
{
  "title": "Learn Spring Boot"
}
```

**Response:**
```json
{
  "id": 1,
  "title": "Learn Spring Boot",
  "done": false
}
```

## 🎨 UI Features

- **Gradient Background**: Modern purple-gray gradient design
- **Glassmorphism**: Frosted glass effect on cards
- **Animations**: Smooth transitions and hover effects
- **Stats Dashboard**: Real-time task statistics
- **Error Handling**: User-friendly error messages
- **Loading States**: Visual feedback during operations

## 🧪 Available Scripts

### Frontend

```bash
npm run dev      # Start development server
npm run build    # Build for production
npm run lint     # Run ESLint
npm run preview  # Preview production build
```

### Backend

```bash
./mvnw spring-boot:run  # Run application
./mvnw test             # Run tests
./mvnw clean install    # Build project
```

## 🔧 Configuration

### Backend Configuration

The application runs on port **8081** by default. To change:

```properties
# src/main/resources/application.properties
server.port=8081
spring.application.name=tinytasks
```

### CORS Configuration

CORS is configured to allow requests from:
- `http://localhost:5173` (Vite dev server)
- `http://localhost:5500` (Live Server)

To modify, edit `WebConfig.java`.

## 📝 Validation Rules

- **Title**: Required, minimum 3 characters
- **ID**: Auto-generated (Long)
- **Done**: Boolean, defaults to false

## 🎯 Learning Objectives

This project demonstrates:
- RESTful API design principles
- Spring Boot MVC architecture
- React hooks (useState, useEffect)
- Async/await with fetch API
- Component-based UI design
- Error handling patterns
- Modern CSS with Tailwind

## 🐛 Known Issues

- Data is stored in-memory (resets on restart)
- No authentication/authorization
- No data persistence (for demo purposes)


## 👨‍💻 Author

Samuel Quintero 

