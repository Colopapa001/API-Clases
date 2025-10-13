# E-Commerce API - Documentación Completa

## Descripción del Proyecto

API REST completa para un sistema de e-commerce desarrollada con Spring Boot, que incluye gestión de usuarios, productos, categorías y pedidos con autenticación JWT.

## Tecnologías Utilizadas

- **Spring Boot 3.5.6**
- **Java 17**
- **Spring Data JPA**
- **Spring Security**
- **JWT (JSON Web Tokens)**
- **H2 Database** (desarrollo)
- **MySQL** (producción)
- **Lombok**
- **Maven**

## Arquitectura del Proyecto

```
e-commerce/
├── src/main/java/com/api/e_commerce/
│   ├── config/              # Configuración de seguridad
│   ├── controller/          # Controladores REST
│   ├── dto/                 # Objetos de transferencia de datos
│   ├── exception/           # Manejo de excepciones
│   ├── model/               # Entidades JPA
│   ├── repository/          # Repositorios JPA
│   └── service/             # Lógica de negocio
```

## Modelo de Datos y Relaciones

### Entidades

1. **Usuario** (usuarios)
   - `id`: Long (PK)
   - `nombre`: String
   - `apellido`: String
   - `email`: String (unique)
   - `password`: String
   - `role`: Role (ENUM)
   - `direccion`: Direccion (Embeddable)
   - **Relaciones**: OneToMany con Pedido

2. **Producto** (productos)
   - `id`: Long (PK)
   - `nombre`: String
   - `descripcion`: String
   - `precio`: Double
   - **Relaciones**: ManyToMany con Categoria

3. **Categoria** (categorias)
   - `id`: Long (PK)
   - `nombre`: String
   - **Relaciones**: ManyToMany con Producto

4. **Pedido** (pedidos)
   - `id`: Long (PK)
   - `detalle`: String
   - `usuario_id`: Long (FK)
   - **Relaciones**: ManyToOne con Usuario

5. **Direccion** (@Embeddable)
   - `calle`: String
   - `numero`: String
   - `localidad`: String
   - `provincia`: String
   - `pais`: String

### Diagrama de Relaciones

```
Usuario (1) ←----→ (N) Pedido
Usuario (1) ←----→ (1) Direccion [Embeddable]
Producto (N) ←----→ (N) Categoria
```

## Endpoints de la API

### Autenticación

#### POST /api/auth/register
Registrar un nuevo usuario.

**Request Body:**
```json
{
  "nombre": "Juan",
  "apellido": "Pérez",
  "email": "juan@example.com",
  "password": "password123",
  "role": "USER"
}
```

**Response:** `200 OK`
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

#### POST /api/auth/login
Iniciar sesión.

**Request Body:**
```json
{
  "email": "juan@example.com",
  "password": "password123"
}
```

**Response:** `200 OK`
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

---

### Categorías

#### GET /api/categorias
Obtener todas las categorías.

**Headers:** `Authorization: Bearer {token}`

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "nombre": "Electrónica"
  }
]
```

#### GET /api/categorias/{id}
Obtener una categoría por ID.

**Response:** `200 OK` | `404 Not Found`

#### POST /api/categorias
Crear una nueva categoría.

**Request Body:**
```json
{
  "nombre": "Electrónica"
}
```

**Response:** `201 Created`

#### PUT /api/categorias/{id}
Actualizar una categoría.

**Request Body:**
```json
{
  "nombre": "Electrónica y Tecnología"
}
```

**Response:** `200 OK` | `404 Not Found`

#### DELETE /api/categorias/{id}
Eliminar una categoría.

**Response:** `204 No Content` | `404 Not Found`

---

### Productos

#### GET /api/productos
Obtener todos los productos.

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "nombre": "iPhone 15",
    "descripcion": "Apple iPhone 15 Pro Max",
    "precio": 1500.00,
    "categoriasIds": [1],
    "categoriasNombres": ["Electrónica"]
  }
]
```

#### GET /api/productos/{id}
Obtener un producto por ID.

**Response:** `200 OK` | `404 Not Found`

#### POST /api/productos
Crear un nuevo producto.

**Request Body:**
```json
{
  "nombre": "iPhone 15",
  "descripcion": "Apple iPhone 15 Pro Max",
  "precio": 1500.00,
  "categoriasIds": [1]
}
```

**Response:** `201 Created`

#### PUT /api/productos/{id}
Actualizar un producto.

**Request Body:**
```json
{
  "nombre": "iPhone 15 Pro",
  "descripcion": "Actualizado",
  "precio": 1450.00,
  "categoriasIds": [1, 2]
}
```

**Response:** `200 OK` | `404 Not Found`

#### DELETE /api/productos/{id}
Eliminar un producto.

**Response:** `204 No Content` | `404 Not Found`

#### POST /api/productos/{productoId}/categorias/{categoriaId}
Agregar una categoría a un producto.

**Response:** `200 OK`

#### DELETE /api/productos/{productoId}/categorias/{categoriaId}
Eliminar una categoría de un producto.

**Response:** `200 OK`

---

### Pedidos

#### GET /api/pedidos
Obtener todos los pedidos.

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "detalle": "Pedido de 2 laptops",
    "usuarioId": 1,
    "usuarioNombre": "Juan",
    "usuarioEmail": "juan@example.com"
  }
]
```

#### GET /api/pedidos/{id}
Obtener un pedido por ID.

**Response:** `200 OK` | `404 Not Found`

#### GET /api/pedidos/usuario/{usuarioId}
Obtener todos los pedidos de un usuario.

**Response:** `200 OK`

#### POST /api/pedidos
Crear un nuevo pedido.

**Request Body:**
```json
{
  "detalle": "Pedido de 2 laptops",
  "usuarioId": 1
}
```

**Response:** `201 Created`

#### PUT /api/pedidos/{id}
Actualizar un pedido.

**Request Body:**
```json
{
  "detalle": "Pedido de 3 laptops (actualizado)"
}
```

**Response:** `200 OK` | `404 Not Found`

#### DELETE /api/pedidos/{id}
Eliminar un pedido.

**Response:** `204 No Content` | `404 Not Found`

---

### Usuarios

#### GET /api/usuarios
Obtener todos los usuarios.

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "nombre": "Juan",
    "apellido": "Pérez",
    "email": "juan@example.com",
    "role": "USER"
  }
]
```

#### GET /api/usuarios/{id}
Obtener un usuario por ID.

**Response:** `200 OK` | `404 Not Found`

#### DELETE /api/usuarios/{id}
Eliminar un usuario.

**Response:** `204 No Content` | `404 Not Found`

---

## Manejo de Excepciones

La API maneja las siguientes excepciones personalizadas:

- `ProductoNotFoundException` - 404
- `CategoriaNotFoundException` - 404
- `PedidoNotFoundException` - 404
- `UsuarioNotFoundException` - 404
- `PrecioNegativoException` - 400
- `CategoriaDuplicadaException` - 409
- `IllegalArgumentException` - 400

**Formato de respuesta de error:**
```json
{
  "timestamp": "2025-10-06T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Producto no encontrado con ID: 1"
}
```

---

## Configuración

### application.properties

```properties
# Database Configuration
spring.datasource.url=jdbc:h2:file:./data/ecommerce
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JWT Configuration
jwt.secret=your-secret-key-here
jwt.expiration=86400000
```

---

## Cómo Ejecutar el Proyecto

### Prerequisitos
- Java 17+
- Maven 3.6+

### Instalación

1. Clonar el repositorio
2. Navegar a la carpeta del proyecto
3. Instalar dependencias:
   ```bash
   mvn clean install
   ```

4. Ejecutar la aplicación:
   ```bash
   mvn spring-boot:run
   ```

5. La API estará disponible en: `http://localhost:8080`

---

## Testing con Postman

1. Importar la colección: `E-Commerce-API.postman_collection.json`
2. Configurar las variables:
   - `baseUrl`: `http://localhost:8080`
   - `token`: Se configura automáticamente al hacer login

### Flujo de prueba recomendado:

1. **Autenticación**
   - Registrar usuario
   - Login (el token se guarda automáticamente)

2. **Categorías**
   - Crear categorías (Electrónica, Ropa, Hogar)
   - Listar categorías

3. **Productos**
   - Crear productos con categorías
   - Listar productos
   - Actualizar productos
   - Agregar/eliminar categorías de productos

4. **Pedidos**
   - Crear pedidos para el usuario
   - Listar pedidos por usuario
   - Actualizar pedidos

---

## Testing con CURL

Ver el archivo `API_TESTS_CURL.md` para ejemplos detallados de comandos CURL.

---

## Seguridad

- Autenticación basada en JWT
- Contraseñas encriptadas con BCrypt
- Roles de usuario (USER, ADMIN)
- Protección de endpoints con Spring Security

---

## Estructura de DTOs

Los DTOs (Data Transfer Objects) se utilizan para:
- Evitar exposición de datos sensibles (passwords)
- Controlar la serialización de relaciones
- Validación de datos de entrada
- Mejor rendimiento en las respuestas

---

## Mejoras Futuras

- [ ] Paginación en los endpoints de listado
- [ ] Filtros y búsqueda avanzada
- [ ] Sistema de roles más complejo
- [ ] Integración con pasarela de pagos
- [ ] Carrito de compras
- [ ] Sistema de inventario (stock)
- [ ] Historial de pedidos con estados
- [ ] Notificaciones por email
- [ ] API de reportes y estadísticas

---

## Autor

Proyecto de API para la materia API - UADE

## Licencia

Este proyecto es de uso educativo.
