# 📋 Lista de Todas las URLs - Referencia Rápida

## ✅ URLs Completas por Categoría

### 🔐 AUTENTICACIÓN (Sin Token)
```
POST http://localhost:8080/api/auth/register
POST http://localhost:8080/api/auth/login
```

### 📦 CATEGORÍAS (Con Token)
```
POST   http://localhost:8080/api/categorias
GET    http://localhost:8080/api/categorias
GET    http://localhost:8080/api/categorias/{id}
PUT    http://localhost:8080/api/categorias/{id}
DELETE http://localhost:8080/api/categorias/{id}
```

### 🛍️ PRODUCTOS (Con Token)
```
POST   http://localhost:8080/api/productos
GET    http://localhost:8080/api/productos
GET    http://localhost:8080/api/productos/{id}
PUT    http://localhost:8080/api/productos/{id}
DELETE http://localhost:8080/api/productos/{id}

POST   http://localhost:8080/api/productos/{id}/categorias/{categoriaId}
DELETE http://localhost:8080/api/productos/{id}/categorias/{categoriaId}
```

### 📋 PEDIDOS (Con Token)
```
POST   http://localhost:8080/api/pedidos
GET    http://localhost:8080/api/pedidos
GET    http://localhost:8080/api/pedidos/{id}
GET    http://localhost:8080/api/pedidos/usuario/{usuarioId}
PUT    http://localhost:8080/api/pedidos/{id}
DELETE http://localhost:8080/api/pedidos/{id}
```

### 👥 USUARIOS (Con Token)
```
GET    http://localhost:8080/api/usuarios
GET    http://localhost:8080/api/usuarios/{id}
DELETE http://localhost:8080/api/usuarios/{id}
```

---

## 📊 Todas las URLs Agrupadas por Método HTTP

### POST (Crear)
```
http://localhost:8080/api/auth/register
http://localhost:8080/api/auth/login
http://localhost:8080/api/categorias
http://localhost:8080/api/productos
http://localhost:8080/api/productos/{id}/categorias/{categoriaId}
http://localhost:8080/api/pedidos
```

### GET (Leer)
```
http://localhost:8080/api/categorias
http://localhost:8080/api/categorias/{id}
http://localhost:8080/api/productos
http://localhost:8080/api/productos/{id}
http://localhost:8080/api/pedidos
http://localhost:8080/api/pedidos/{id}
http://localhost:8080/api/pedidos/usuario/{usuarioId}
http://localhost:8080/api/usuarios
http://localhost:8080/api/usuarios/{id}
```

### PUT (Actualizar)
```
http://localhost:8080/api/categorias/{id}
http://localhost:8080/api/productos/{id}
http://localhost:8080/api/pedidos/{id}
```

### DELETE (Eliminar)
```
http://localhost:8080/api/categorias/{id}
http://localhost:8080/api/productos/{id}
http://localhost:8080/api/productos/{id}/categorias/{categoriaId}
http://localhost:8080/api/pedidos/{id}
http://localhost:8080/api/usuarios/{id}
```

---

## 🚀 Base URL
```
http://localhost:8080
```

## 🔑 Header de Autorización (para endpoints protegidos)
```
Authorization: Bearer {tu-token-jwt}
```

---

## 📂 Mapeo Archivo → URL

| Archivo JSON | URL Completa |
|-------------|--------------|
| 01-register-user1.json | http://localhost:8080/api/auth/register |
| 01-register-user2.json | http://localhost:8080/api/auth/register |
| 01-register-admin.json | http://localhost:8080/api/auth/register |
| 02-login-user.json | http://localhost:8080/api/auth/login |
| 03-categoria-electronica.json | http://localhost:8080/api/categorias |
| 03-categoria-ropa.json | http://localhost:8080/api/categorias |
| 03-categoria-hogar.json | http://localhost:8080/api/categorias |
| 03-categoria-deportes.json | http://localhost:8080/api/categorias |
| 03-categoria-libros.json | http://localhost:8080/api/categorias |
| 04-producto-laptop.json | http://localhost:8080/api/productos |
| 04-producto-iphone.json | http://localhost:8080/api/productos |
| 04-producto-macbook.json | http://localhost:8080/api/productos |
| 04-producto-camiseta.json | http://localhost:8080/api/productos |
| 04-producto-zapatillas.json | http://localhost:8080/api/productos |
| 04-producto-mesa.json | http://localhost:8080/api/productos |
| 04-producto-bicicleta.json | http://localhost:8080/api/productos |
| 04-producto-libro.json | http://localhost:8080/api/productos |
| 05-update-precio.json | http://localhost:8080/api/productos/{id} |
| 05-update-producto-completo.json | http://localhost:8080/api/productos/{id} |
| 06-pedido-laptop.json | http://localhost:8080/api/pedidos |
| 06-pedido-iphone.json | http://localhost:8080/api/pedidos |
| 06-pedido-empresarial.json | http://localhost:8080/api/pedidos |
| 06-pedido-ropa.json | http://localhost:8080/api/pedidos |
| 07-update-pedido.json | http://localhost:8080/api/pedidos/{id} |
| 08-test-precio-negativo-ERROR.json | http://localhost:8080/api/productos |
| 08-test-multiples-categorias.json | http://localhost:8080/api/productos |

---

## ⚡ Quick Copy - Orden Secuencial

**1. Register:**
```
POST http://localhost:8080/api/auth/register
```

**2. Login:**
```
POST http://localhost:8080/api/auth/login
```

**3. Crear Categoría:**
```
POST http://localhost:8080/api/categorias
```

**4. Listar Categorías:**
```
GET http://localhost:8080/api/categorias
```

**5. Crear Producto:**
```
POST http://localhost:8080/api/productos
```

**6. Listar Productos:**
```
GET http://localhost:8080/api/productos
```

**7. Crear Pedido:**
```
POST http://localhost:8080/api/pedidos
```

**8. Listar Pedidos:**
```
GET http://localhost:8080/api/pedidos
```

---

## 🎯 URLs para Testing Rápido en Orden

```bash
# Paso 1: Autenticación
POST http://localhost:8080/api/auth/register  # Body: 01-register-user1.json
POST http://localhost:8080/api/auth/login     # Body: 02-login-user.json → Guardar token

# Paso 2: Setup (con token)
POST http://localhost:8080/api/categorias     # Body: 03-categoria-electronica.json
POST http://localhost:8080/api/productos      # Body: 04-producto-laptop.json

# Paso 3: Verificar (con token)
GET http://localhost:8080/api/categorias
GET http://localhost:8080/api/productos

# Paso 4: Pedidos (con token)
POST http://localhost:8080/api/pedidos        # Body: 06-pedido-laptop.json
GET http://localhost:8080/api/pedidos

# Paso 5: Actualizar (con token)
PUT http://localhost:8080/api/productos/1     # Body: 05-update-precio.json
PUT http://localhost:8080/api/pedidos/1       # Body: 07-update-pedido.json
```

---

¡Todas las URLs organizadas y listas para usar! 🎉
