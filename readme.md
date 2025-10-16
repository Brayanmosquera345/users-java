
# 🧩 API REST de Usuarios - Prueba Técnica (Spring Boot + Arquitectura Hexagonal)

Este proyecto implementa una **API REST sencilla para registrar y listar usuarios**, desarrollada con **Spring Boot 3**, aplicando **principios de arquitectura hexagonal** para mantener un diseño modular, escalable y fácil de mantener.

---

## 🚀 Tecnologías utilizadas

- **Java 17**
- **Spring Boot 3**
- **Spring Web**
- **Lombok**

---

## 🧱 Arquitectura aplicada

El proyecto está estructurado bajo una arquitectura **hexagonal (puertos y adaptadores)**:

```

src/
├── domain/               # Lógica del dominio y entidades
│    ├── model/           # Entidades de negocio (User)
│    ├── repository/      # Interfaces de repositorio
│    └── exception/       # Excepciones personalizadas
├── application/          # Casos de uso (servicios de aplicación)
└── infrastructure/       # Adaptadores (controladores REST, repositorios, config)
├── controller/      # Controladores y manejadores de excepciones
├── dto/             # Objetos de transferencia (Request/Response)
├── repository/      # Implementaciones del repositorio (InMemory)
└── config/          # Configuración (Swagger)

````

> Esta separación permite intercambiar fácilmente la capa de infraestructura (por ejemplo, reemplazar el repositorio en memoria por uno en base de datos) sin afectar la lógica del dominio.

---

## ⚙️ Ejecución del proyecto

### 1️⃣ Clonar el repositorio

```bash
git clone https://github.com/Brayanmosquera345/users-java.git
cd users-java
````

### 2️⃣ Ejecutar con Maven

```bash
./mvnw spring-boot:run
```

La aplicación se levantará en:

```
http://localhost:8080
```

---

## 🧩 Endpoints

### 📌 **POST /users**

Registra un nuevo usuario en memoria.

**Request**

```json
{
  "id": 1,
  "name": "Juan Pérez",
  "email": "juan@example.com"
}
```

**Response (200)**

```json
{
  "message": "Usuario registrado exitosamente"
}
```

**Response (400 - Email duplicado)**

```json
{
  "message": "El email 'ana.lopez@example.com' ya está registrado.",
  "status": 400,
  "timestamp": "2025-10-16T15:41:41.8496346"
}
```

---

### 📌 **GET /users**

Obtiene la lista de usuarios registrados durante la sesión actual.

**Response (200)**

```json
[
  {
    "id": 1,
    "name": "Juan Pérez",
    "email": "juan@example.com"
  },
  {
    "id": 2,
    "name": "Ana López",
    "email": "ana@example.com"
  }
]
```

---


## 🧠 Manejo de errores

Los errores son manejados globalmente mediante un `@RestControllerAdvice`, devolviendo respuestas con formato JSON consistente:

**Ejemplo:**

```json
{
  "message": "El email 'juan@example.com' ya está registrado.",
  "status": 400,
  "timestamp": "2025-10-16T15:30:42.123"
}
```



