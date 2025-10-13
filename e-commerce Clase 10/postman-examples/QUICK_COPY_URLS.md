# 🚀 URLs Listas para Copiar - Guía Rápida Postman

## ⚡ Copia y Pega Directo en Postman

### 🔐 PASO 1: AUTENTICACIÓN (Sin Token)

#### 1.1 Registrar Usuario
```
POST http://localhost:8080/api/auth/register
```
**Body (raw/JSON):** Copiar de `01-register-user1.json`

#### 1.2 Login
```
POST http://localhost:8080/api/auth/login
```
**Body (raw/JSON):** Copiar de `02-login-user.json`
**⚠️ GUARDAR EL TOKEN DE LA RESPUESTA**

---

### 📦 PASO 2: CATEGORÍAS (Requiere Token)

#### 2.1 Crear Categoría Electrónica
```
POST http://localhost:8080/api/categorias
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `03-categoria-electronica.json`

#### 2.2 Crear Categoría Ropa
```
POST http://localhost:8080/api/categorias
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `03-categoria-ropa.json`

#### 2.3 Crear Categoría Hogar
```
POST http://localhost:8080/api/categorias
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `03-categoria-hogar.json`

#### 2.4 Crear Categoría Deportes
```
POST http://localhost:8080/api/categorias
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `03-categoria-deportes.json`

#### 2.5 Crear Categoría Libros
```
POST http://localhost:8080/api/categorias
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `03-categoria-libros.json`

#### 2.6 Ver Todas las Categorías
```
GET http://localhost:8080/api/categorias
```
**Header:** `Authorization: Bearer {tu-token}`

#### 2.7 Ver Categoría por ID
```
GET http://localhost:8080/api/categorias/1
```
**Header:** `Authorization: Bearer {tu-token}`

#### 2.8 Actualizar Categoría
```
PUT http://localhost:8080/api/categorias/1
```
**Header:** `Authorization: Bearer {tu-token}`
**Body (ejemplo):**
```json
{
  "nombre": "Electrónica y Tecnología"
}
```

#### 2.9 Eliminar Categoría
```
DELETE http://localhost:8080/api/categorias/1
```
**Header:** `Authorization: Bearer {tu-token}`

---

### 🛍️ PASO 3: PRODUCTOS (Requiere Token)

#### 3.1 Crear Producto Laptop
```
POST http://localhost:8080/api/productos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `04-producto-laptop.json`

#### 3.2 Crear Producto iPhone
```
POST http://localhost:8080/api/productos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `04-producto-iphone.json`

#### 3.3 Crear Producto MacBook
```
POST http://localhost:8080/api/productos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `04-producto-macbook.json`

#### 3.4 Crear Producto Camiseta
```
POST http://localhost:8080/api/productos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `04-producto-camiseta.json`

#### 3.5 Crear Producto Zapatillas
```
POST http://localhost:8080/api/productos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `04-producto-zapatillas.json`

#### 3.6 Crear Producto Mesa
```
POST http://localhost:8080/api/productos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `04-producto-mesa.json`

#### 3.7 Crear Producto Bicicleta
```
POST http://localhost:8080/api/productos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `04-producto-bicicleta.json`

#### 3.8 Crear Producto Libro
```
POST http://localhost:8080/api/productos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `04-producto-libro.json`

#### 3.9 Ver Todos los Productos
```
GET http://localhost:8080/api/productos
```
**Header:** `Authorization: Bearer {tu-token}`

#### 3.10 Ver Producto por ID
```
GET http://localhost:8080/api/productos/1
```
**Header:** `Authorization: Bearer {tu-token}`

#### 3.11 Actualizar Precio de Producto
```
PUT http://localhost:8080/api/productos/1
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `05-update-precio.json`

#### 3.12 Actualizar Producto Completo
```
PUT http://localhost:8080/api/productos/1
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `05-update-producto-completo.json`

#### 3.13 Eliminar Producto
```
DELETE http://localhost:8080/api/productos/1
```
**Header:** `Authorization: Bearer {tu-token}`

#### 3.14 Agregar Categoría a Producto
```
POST http://localhost:8080/api/productos/1/categorias/2
```
**Header:** `Authorization: Bearer {tu-token}`
*Cambia los IDs según tus necesidades*

#### 3.15 Quitar Categoría de Producto
```
DELETE http://localhost:8080/api/productos/1/categorias/2
```
**Header:** `Authorization: Bearer {tu-token}`
*Cambia los IDs según tus necesidades*

---

### 📋 PASO 4: PEDIDOS (Requiere Token)

#### 4.1 Crear Pedido de Laptop
```
POST http://localhost:8080/api/pedidos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `06-pedido-laptop.json`

#### 4.2 Crear Pedido de iPhone
```
POST http://localhost:8080/api/pedidos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `06-pedido-iphone.json`

#### 4.3 Crear Pedido Empresarial
```
POST http://localhost:8080/api/pedidos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `06-pedido-empresarial.json`

#### 4.4 Crear Pedido de Ropa
```
POST http://localhost:8080/api/pedidos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `06-pedido-ropa.json`

#### 4.5 Ver Todos los Pedidos
```
GET http://localhost:8080/api/pedidos
```
**Header:** `Authorization: Bearer {tu-token}`

#### 4.6 Ver Pedido por ID
```
GET http://localhost:8080/api/pedidos/1
```
**Header:** `Authorization: Bearer {tu-token}`

#### 4.7 Ver Pedidos de un Usuario
```
GET http://localhost:8080/api/pedidos/usuario/1
```
**Header:** `Authorization: Bearer {tu-token}`
*Cambia el ID según el usuario*

#### 4.8 Actualizar Pedido
```
PUT http://localhost:8080/api/pedidos/1
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `07-update-pedido.json`

#### 4.9 Eliminar Pedido
```
DELETE http://localhost:8080/api/pedidos/1
```
**Header:** `Authorization: Bearer {tu-token}`

---

### 👥 PASO 5: USUARIOS (Requiere Token)

#### 5.1 Ver Todos los Usuarios
```
GET http://localhost:8080/api/usuarios
```
**Header:** `Authorization: Bearer {tu-token}`

#### 5.2 Ver Usuario por ID
```
GET http://localhost:8080/api/usuarios/1
```
**Header:** `Authorization: Bearer {tu-token}`

#### 5.3 Eliminar Usuario
```
DELETE http://localhost:8080/api/usuarios/1
```
**Header:** `Authorization: Bearer {tu-token}`

---

### 🧪 PASO 6: TESTS Y VALIDACIONES

#### 6.1 Test Precio Negativo (Debe dar ERROR 400)
```
POST http://localhost:8080/api/productos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `08-test-precio-negativo-ERROR.json`
**Resultado esperado:** ❌ Error 400 - Precio no puede ser negativo

#### 6.2 Test Múltiples Categorías
```
POST http://localhost:8080/api/productos
```
**Header:** `Authorization: Bearer {tu-token}`
**Body:** Copiar de `08-test-multiples-categorias.json`
**Resultado esperado:** ✅ Producto creado con 2 categorías

---

## 📝 Plantilla Rápida para Postman

### Configurar Header de Autorización
En Postman, pestaña **Headers**:
```
Key: Authorization
Value: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

### Configurar Body JSON
En Postman, pestaña **Body**:
1. Selecciona: **raw**
2. Tipo: **JSON**
3. Pega el contenido del archivo .json correspondiente

---

## 🎯 Workflow Completo en 2 Minutos

```bash
# 1. REGISTER (SIN TOKEN)
POST http://localhost:8080/api/auth/register
Body: 01-register-user1.json

# 2. LOGIN (SIN TOKEN) → GUARDAR TOKEN
POST http://localhost:8080/api/auth/login
Body: 02-login-user.json

# 3. CREAR CATEGORÍA (CON TOKEN)
POST http://localhost:8080/api/categorias
Header: Authorization: Bearer {token}
Body: 03-categoria-electronica.json

# 4. CREAR PRODUCTO (CON TOKEN)
POST http://localhost:8080/api/productos
Header: Authorization: Bearer {token}
Body: 04-producto-laptop.json

# 5. VER PRODUCTOS (CON TOKEN)
GET http://localhost:8080/api/productos
Header: Authorization: Bearer {token}

# 6. CREAR PEDIDO (CON TOKEN)
POST http://localhost:8080/api/pedidos
Header: Authorization: Bearer {token}
Body: 06-pedido-laptop.json

# ✅ LISTO!
```

---

## 💡 Tips Rápidos

### Guardar Token Automáticamente en Postman
En el request de **Login**, pestaña **Tests**, agregar:
```javascript
if (pm.response.code === 200) {
    const jsonData = pm.response.json();
    pm.collectionVariables.set('token', jsonData.token);
    console.log('Token guardado!');
}
```

### Usar Token en Todos los Requests
En **Headers**:
```
Authorization: Bearer {{token}}
```

### Verificar que el Server está Corriendo
```
GET http://localhost:8080/actuator/health
```
No requiere token. Debe responder: `{"status":"UP"}`

---

¡Todas las URLs listas para copiar y pegar! 🎉
