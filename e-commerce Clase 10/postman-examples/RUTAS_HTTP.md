# 🗺️ ÍNDICE DE RUTAS HTTP - Ejemplos JSON

## 📋 Guía Rápida de Endpoints y Archivos

### 🔐 AUTENTICACIÓN

#### POST /api/auth/register
**Registrar nuevos usuarios:**
- `01-register-user1.json` → http://localhost:8080/api/auth/register
- `01-register-user2.json` → http://localhost:8080/api/auth/register
- `01-register-admin.json` → http://localhost:8080/api/auth/register

#### POST /api/auth/login
**Iniciar sesión:**
- `02-login-user.json` → http://localhost:8080/api/auth/login

---

### 📦 CATEGORÍAS

#### POST /api/categorias
**Crear categorías:**
- `03-categoria-electronica.json` → http://localhost:8080/api/categorias
- `03-categoria-ropa.json` → http://localhost:8080/api/categorias
- `03-categoria-hogar.json` → http://localhost:8080/api/categorias
- `03-categoria-deportes.json` → http://localhost:8080/api/categorias
- `03-categoria-libros.json` → http://localhost:8080/api/categorias

#### GET /api/categorias
**Listar todas las categorías:**
```
GET http://localhost:8080/api/categorias
Header: Authorization: Bearer {token}
```

#### GET /api/categorias/{id}
**Obtener categoría por ID:**
```
GET http://localhost:8080/api/categorias/1
Header: Authorization: Bearer {token}
```

#### PUT /api/categorias/{id}
**Actualizar categoría:**
```
PUT http://localhost:8080/api/categorias/1
Header: Authorization: Bearer {token}
Body: JSON con nuevo nombre
```

#### DELETE /api/categorias/{id}
**Eliminar categoría:**
```
DELETE http://localhost:8080/api/categorias/1
Header: Authorization: Bearer {token}
```

---

### 🛍️ PRODUCTOS

#### POST /api/productos
**Crear productos:**
- `04-producto-laptop.json` → http://localhost:8080/api/productos
- `04-producto-iphone.json` → http://localhost:8080/api/productos
- `04-producto-macbook.json` → http://localhost:8080/api/productos
- `04-producto-camiseta.json` → http://localhost:8080/api/productos
- `04-producto-zapatillas.json` → http://localhost:8080/api/productos
- `04-producto-mesa.json` → http://localhost:8080/api/productos
- `04-producto-bicicleta.json` → http://localhost:8080/api/productos
- `04-producto-libro.json` → http://localhost:8080/api/productos

#### GET /api/productos
**Listar todos los productos:**
```
GET http://localhost:8080/api/productos
Header: Authorization: Bearer {token}
```

#### GET /api/productos/{id}
**Obtener producto por ID:**
```
GET http://localhost:8080/api/productos/1
Header: Authorization: Bearer {token}
```

#### PUT /api/productos/{id}
**Actualizar producto:**
- `05-update-precio.json` → http://localhost:8080/api/productos/1
- `05-update-producto-completo.json` → http://localhost:8080/api/productos/1

#### DELETE /api/productos/{id}
**Eliminar producto:**
```
DELETE http://localhost:8080/api/productos/1
Header: Authorization: Bearer {token}
```

#### POST /api/productos/{id}/categorias/{categoriaId}
**Agregar categoría a producto:**
```
POST http://localhost:8080/api/productos/1/categorias/2
Header: Authorization: Bearer {token}
```

#### DELETE /api/productos/{id}/categorias/{categoriaId}
**Quitar categoría de producto:**
```
DELETE http://localhost:8080/api/productos/1/categorias/2
Header: Authorization: Bearer {token}
```

---

### 📋 PEDIDOS

#### POST /api/pedidos
**Crear pedidos:**
- `06-pedido-laptop.json` → http://localhost:8080/api/pedidos
- `06-pedido-iphone.json` → http://localhost:8080/api/pedidos
- `06-pedido-empresarial.json` → http://localhost:8080/api/pedidos
- `06-pedido-ropa.json` → http://localhost:8080/api/pedidos

#### GET /api/pedidos
**Listar todos los pedidos:**
```
GET http://localhost:8080/api/pedidos
Header: Authorization: Bearer {token}
```

#### GET /api/pedidos/{id}
**Obtener pedido por ID:**
```
GET http://localhost:8080/api/pedidos/1
Header: Authorization: Bearer {token}
```

#### GET /api/pedidos/usuario/{usuarioId}
**Obtener pedidos de un usuario:**
```
GET http://localhost:8080/api/pedidos/usuario/1
Header: Authorization: Bearer {token}
```

#### PUT /api/pedidos/{id}
**Actualizar pedido:**
- `07-update-pedido.json` → http://localhost:8080/api/pedidos/1

#### DELETE /api/pedidos/{id}
**Eliminar pedido:**
```
DELETE http://localhost:8080/api/pedidos/1
Header: Authorization: Bearer {token}
```

---

### 👥 USUARIOS

#### GET /api/usuarios
**Listar todos los usuarios:**
```
GET http://localhost:8080/api/usuarios
Header: Authorization: Bearer {token}
```

#### GET /api/usuarios/{id}
**Obtener usuario por ID:**
```
GET http://localhost:8080/api/usuarios/1
Header: Authorization: Bearer {token}
```

#### DELETE /api/usuarios/{id}
**Eliminar usuario:**
```
DELETE http://localhost:8080/api/usuarios/1
Header: Authorization: Bearer {token}
```

---

### 🧪 TESTS Y VALIDACIONES

#### Test: Precio Negativo (debe fallar con 400)
- `08-test-precio-negativo-ERROR.json` → http://localhost:8080/api/productos

#### Test: Múltiples Categorías
- `08-test-multiples-categorias.json` → http://localhost:8080/api/productos

---

## 📊 Resumen por Método HTTP

### POST (Crear)
- `/api/auth/register` - Registrar usuario
- `/api/auth/login` - Login
- `/api/categorias` - Crear categoría
- `/api/productos` - Crear producto
- `/api/productos/{id}/categorias/{catId}` - Agregar categoría a producto
- `/api/pedidos` - Crear pedido

### GET (Leer)
- `/api/categorias` - Listar categorías
- `/api/categorias/{id}` - Obtener categoría
- `/api/productos` - Listar productos
- `/api/productos/{id}` - Obtener producto
- `/api/pedidos` - Listar pedidos
- `/api/pedidos/{id}` - Obtener pedido
- `/api/pedidos/usuario/{id}` - Pedidos por usuario
- `/api/usuarios` - Listar usuarios
- `/api/usuarios/{id}` - Obtener usuario

### PUT (Actualizar)
- `/api/categorias/{id}` - Actualizar categoría
- `/api/productos/{id}` - Actualizar producto
- `/api/pedidos/{id}` - Actualizar pedido

### DELETE (Eliminar)
- `/api/categorias/{id}` - Eliminar categoría
- `/api/productos/{id}` - Eliminar producto
- `/api/productos/{id}/categorias/{catId}` - Quitar categoría
- `/api/pedidos/{id}` - Eliminar pedido
- `/api/usuarios/{id}` - Eliminar usuario

---

## 💡 Cómo Usar en Postman

### 1. Configurar Variables
```
baseUrl = http://localhost:8080
token = (se obtiene del login)
```

### 2. Workflow Básico

**Paso 1: Registrar y Login**
```
POST {{baseUrl}}/api/auth/register
Body: 01-register-user1.json

POST {{baseUrl}}/api/auth/login
Body: 02-login-user.json
→ Copiar el token de la respuesta
```

**Paso 2: Crear Categorías**
```
POST {{baseUrl}}/api/categorias
Header: Authorization: Bearer {{token}}
Body: 03-categoria-electronica.json
```

**Paso 3: Crear Productos**
```
POST {{baseUrl}}/api/productos
Header: Authorization: Bearer {{token}}
Body: 04-producto-laptop.json
```

**Paso 4: Crear Pedidos**
```
POST {{baseUrl}}/api/pedidos
Header: Authorization: Bearer {{token}}
Body: 06-pedido-laptop.json
```

---

## 🔗 URLs Completas por Archivo

| Archivo | Método | URL Completa |
|---------|--------|--------------|
| 01-register-user1.json | POST | http://localhost:8080/api/auth/register |
| 01-register-user2.json | POST | http://localhost:8080/api/auth/register |
| 01-register-admin.json | POST | http://localhost:8080/api/auth/register |
| 02-login-user.json | POST | http://localhost:8080/api/auth/login |
| 03-categoria-electronica.json | POST | http://localhost:8080/api/categorias |
| 03-categoria-ropa.json | POST | http://localhost:8080/api/categorias |
| 03-categoria-hogar.json | POST | http://localhost:8080/api/categorias |
| 03-categoria-deportes.json | POST | http://localhost:8080/api/categorias |
| 03-categoria-libros.json | POST | http://localhost:8080/api/categorias |
| 04-producto-laptop.json | POST | http://localhost:8080/api/productos |
| 04-producto-iphone.json | POST | http://localhost:8080/api/productos |
| 04-producto-macbook.json | POST | http://localhost:8080/api/productos |
| 04-producto-camiseta.json | POST | http://localhost:8080/api/productos |
| 04-producto-zapatillas.json | POST | http://localhost:8080/api/productos |
| 04-producto-mesa.json | POST | http://localhost:8080/api/productos |
| 04-producto-bicicleta.json | POST | http://localhost:8080/api/productos |
| 04-producto-libro.json | POST | http://localhost:8080/api/productos |
| 05-update-precio.json | PUT | http://localhost:8080/api/productos/{id} |
| 05-update-producto-completo.json | PUT | http://localhost:8080/api/productos/{id} |
| 06-pedido-laptop.json | POST | http://localhost:8080/api/pedidos |
| 06-pedido-iphone.json | POST | http://localhost:8080/api/pedidos |
| 06-pedido-empresarial.json | POST | http://localhost:8080/api/pedidos |
| 06-pedido-ropa.json | POST | http://localhost:8080/api/pedidos |
| 07-update-pedido.json | PUT | http://localhost:8080/api/pedidos/{id} |
| 08-test-precio-negativo-ERROR.json | POST | http://localhost:8080/api/productos |
| 08-test-multiples-categorias.json | POST | http://localhost:8080/api/productos |

---

## ⚡ Quick Start

### Secuencia Rápida (Copiar y pegar en Postman):

```
1. POST http://localhost:8080/api/auth/register
   Body: 01-register-user1.json

2. POST http://localhost:8080/api/auth/login
   Body: 02-login-user.json
   → Guardar token

3. POST http://localhost:8080/api/categorias
   Header: Authorization: Bearer {token}
   Body: 03-categoria-electronica.json

4. POST http://localhost:8080/api/productos
   Header: Authorization: Bearer {token}
   Body: 04-producto-laptop.json

5. POST http://localhost:8080/api/pedidos
   Header: Authorization: Bearer {token}
   Body: 06-pedido-laptop.json

6. GET http://localhost:8080/api/productos
   Header: Authorization: Bearer {token}
```

---

¡Todas las rutas HTTP documentadas y listas para usar! 🚀
