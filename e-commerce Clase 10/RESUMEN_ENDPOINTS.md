# Resumen de Endpoints Creados - E-Commerce API

## ✅ Componentes Completados

### 📦 Entidades (Models)
- ✅ **Usuario** - Con dirección embebida y relación OneToMany con Pedido
- ✅ **Producto** - Con relación ManyToMany con Categoria
- ✅ **Categoria** - Con relación ManyToMany con Producto
- ✅ **Pedido** - Con relación ManyToOne con Usuario
- ✅ **Direccion** - Clase @Embeddable dentro de Usuario

### 🗃️ Repositorios (Repositories)
- ✅ **UsuarioRepository**
- ✅ **ProductoRepository**
- ✅ **CategoriaRepository**
- ✅ **PedidoRepository**

### 🔧 Servicios (Services)
- ✅ **AuthenticationService**
- ✅ **UsuarioService** - CRUD completo con DTOs
- ✅ **ProductoService** - CRUD completo + gestión de categorías
- ✅ **CategoriaService** - CRUD completo
- ✅ **PedidoService** - CRUD completo + filtro por usuario

### 🎯 Controladores (Controllers)
- ✅ **AuthenticationController** - Register y Login
- ✅ **UsuarioController** - GET all, GET by ID, DELETE
- ✅ **ProductoController** - CRUD completo + agregar/eliminar categorías
- ✅ **CategoriaController** - CRUD completo
- ✅ **PedidoController** - CRUD completo + GET por usuario

### 📋 DTOs (Data Transfer Objects)
- ✅ **LoginRequest**
- ✅ **RegisterRequest**
- ✅ **UsuarioDTO**
- ✅ **ProductoDTO**
- ✅ **ProductoUpdateDTO**
- ✅ **CategoriaDTO**
- ✅ **PedidoDTO**

### ⚠️ Excepciones (Exceptions)
- ✅ **ProductoNotFoundException**
- ✅ **CategoriaNotFoundException**
- ✅ **PedidoNotFoundException**
- ✅ **UsuarioNotFoundException**
- ✅ **PrecioNegativoException**
- ✅ **CategoriaDuplicadaException**
- ✅ **GlobalExceptionHandler** - Manejo centralizado de errores

### 🔐 Seguridad
- ✅ **SecurityConfig** - Configuración de Spring Security con JWT
- ✅ Autenticación con JWT
- ✅ Roles de usuario (USER, ADMIN)

---

## 📊 Tabla de Endpoints

| Método | Endpoint | Descripción | Auth |
|--------|----------|-------------|------|
| **AUTENTICACIÓN** |
| POST | `/api/auth/register` | Registrar usuario | ❌ |
| POST | `/api/auth/login` | Iniciar sesión | ❌ |
| **CATEGORÍAS** |
| GET | `/api/categorias` | Listar todas | ✅ |
| GET | `/api/categorias/{id}` | Obtener por ID | ✅ |
| POST | `/api/categorias` | Crear categoría | ✅ |
| PUT | `/api/categorias/{id}` | Actualizar categoría | ✅ |
| DELETE | `/api/categorias/{id}` | Eliminar categoría | ✅ |
| **PRODUCTOS** |
| GET | `/api/productos` | Listar todos | ✅ |
| GET | `/api/productos/{id}` | Obtener por ID | ✅ |
| POST | `/api/productos` | Crear producto | ✅ |
| PUT | `/api/productos/{id}` | Actualizar producto | ✅ |
| DELETE | `/api/productos/{id}` | Eliminar producto | ✅ |
| POST | `/api/productos/{id}/categorias/{catId}` | Agregar categoría | ✅ |
| DELETE | `/api/productos/{id}/categorias/{catId}` | Quitar categoría | ✅ |
| **PEDIDOS** |
| GET | `/api/pedidos` | Listar todos | ✅ |
| GET | `/api/pedidos/{id}` | Obtener por ID | ✅ |
| GET | `/api/pedidos/usuario/{userId}` | Por usuario | ✅ |
| POST | `/api/pedidos` | Crear pedido | ✅ |
| PUT | `/api/pedidos/{id}` | Actualizar pedido | ✅ |
| DELETE | `/api/pedidos/{id}` | Eliminar pedido | ✅ |
| **USUARIOS** |
| GET | `/api/usuarios` | Listar todos | ✅ |
| GET | `/api/usuarios/{id}` | Obtener por ID | ✅ |
| DELETE | `/api/usuarios/{id}` | Eliminar usuario | ✅ |

**Total: 25 endpoints operativos**

---

## 🔗 Relaciones Implementadas

```
┌─────────────┐
│   Usuario   │
│  (1 tabla)  │
│             │
│ + direccion │ ←── @Embeddable (Direccion)
│   (5 campos)│
└──────┬──────┘
       │ OneToMany
       │
       ↓
┌──────────────┐
│    Pedido    │
│             │
│ + usuario_id │ ──→ ManyToOne a Usuario
└──────────────┘


┌──────────────┐              ┌───────────────┐
│   Producto   │              │   Categoria   │
│              │              │               │
│              │ ←─ManyToMany→│               │
│              │              │               │
└──────────────┘              └───────────────┘
        ↓                              ↓
  (productos_categorias) - Tabla intermedia
```

---

## 🧪 Testing Disponible

### 1. **Postman Collection**
- Archivo: `E-Commerce-API.postman_collection.json`
- 25 requests pre-configurados
- Variables de entorno automáticas
- Script de login que guarda el token

### 2. **CURL Scripts**
- Archivo: `API_TESTS_CURL.md`
- Comandos listos para copiar/pegar
- Formato Windows (PowerShell)
- Ejemplos completos de cada endpoint

---

## 🚀 Flujo de Trabajo Típico

### 1️⃣ Iniciar la aplicación
```bash
mvn spring-boot:run
```

### 2️⃣ Registrar usuario
```bash
POST /api/auth/register
{
  "nombre": "Juan",
  "email": "juan@example.com",
  "password": "pass123",
  "role": "USER"
}
```

### 3️⃣ Login y obtener token
```bash
POST /api/auth/login
{
  "email": "juan@example.com",
  "password": "pass123"
}
# Respuesta: { "token": "eyJ..." }
```

### 4️⃣ Crear categorías
```bash
POST /api/categorias
Authorization: Bearer {token}
{
  "nombre": "Electrónica"
}
```

### 5️⃣ Crear productos con categorías
```bash
POST /api/productos
{
  "nombre": "iPhone 15",
  "descripcion": "Apple iPhone 15",
  "precio": 1500.00,
  "categoriasIds": [1]
}
```

### 6️⃣ Crear pedido
```bash
POST /api/pedidos
{
  "detalle": "Pedido de 2 iPhones",
  "usuarioId": 1
}
```

---

## 📝 Características Destacadas

### ✨ Buenas Prácticas Implementadas
- ✅ Separación en capas (Controller, Service, Repository)
- ✅ DTOs para no exponer entidades directamente
- ✅ Manejo centralizado de excepciones
- ✅ Validación de datos
- ✅ Transacciones con `@Transactional`
- ✅ Inyección de dependencias con constructor
- ✅ Uso de Lombok para reducir boilerplate
- ✅ ResponseEntity con códigos HTTP apropiados

### 🔒 Seguridad
- JWT para autenticación
- Passwords encriptados con BCrypt
- Protección de endpoints
- Roles de usuario

### 📦 Relaciones JPA
- OneToMany: Usuario → Pedidos
- ManyToOne: Pedido → Usuario
- ManyToMany: Producto ↔ Categoria
- Embeddable: Usuario → Direccion

### 🎯 Funcionalidades Extra
- Agregar/quitar categorías de productos
- Filtrar pedidos por usuario
- Prevención de categorías duplicadas
- Validación de precios negativos

---

## 🐛 Errores Manejados

| Error | Código | Mensaje |
|-------|--------|---------|
| Producto no encontrado | 404 | "Producto no encontrado con ID: X" |
| Categoría no encontrada | 404 | "Categoría no encontrada con ID: X" |
| Pedido no encontrado | 404 | "Pedido no encontrado con ID: X" |
| Usuario no encontrado | 404 | "Usuario no encontrado con ID: X" |
| Precio negativo | 400 | "El precio no puede ser negativo" |
| Categoría duplicada | 409 | "Ya existe una categoría con el nombre: X" |

---

## 📂 Archivos de Documentación

1. **README.md** - Documentación completa del proyecto
2. **API_TESTS_CURL.md** - Comandos CURL para testing
3. **E-Commerce-API.postman_collection.json** - Colección Postman
4. **RESUMEN_ENDPOINTS.md** - Este archivo

---

## ✅ Checklist de Completitud

- [x] Entities con relaciones
- [x] Repositories
- [x] Services con lógica de negocio
- [x] Controllers con endpoints REST
- [x] DTOs para transferencia de datos
- [x] Excepciones personalizadas
- [x] Manejo global de errores
- [x] Autenticación JWT
- [x] Documentación completa
- [x] Tests con Postman
- [x] Tests con CURL
- [x] Compilación exitosa
- [x] Relaciones JPA correctas
- [x] Validaciones implementadas

---

## 🎓 Proyecto Completo para Materia API - UADE

Este proyecto cumple con todos los requisitos:
- ✅ Entities con relaciones
- ✅ Controllers con endpoints REST
- ✅ Services con lógica de negocio
- ✅ Repositories para acceso a datos
- ✅ DTOs para transferencia
- ✅ Exceptions personalizadas
- ✅ Tests con Postman y CURL

**¡Proyecto listo para presentar!** 🚀
