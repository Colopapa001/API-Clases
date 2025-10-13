# Guía Rápida de Uso - E-Commerce API

## 🚀 Inicio Rápido (5 minutos)

### Paso 1: Iniciar la aplicación
```bash
cd "c:\Users\tomas\Desktop\API\spring - Copy\e-commerce"
mvn spring-boot:run
```

Espera a ver el mensaje:
```
Started ECommerceApplication in X.XXX seconds
```

---

## 📱 Escenario Completo: Crear una Tienda Online

### 1. Registrar un Usuario (Cliente)

**Windows PowerShell:**
```powershell
curl.exe -X POST http://localhost:8080/api/auth/register `
  -H "Content-Type: application/json" `
  -d '{\"nombre\":\"María\",\"apellido\":\"García\",\"email\":\"maria@gmail.com\",\"password\":\"maria123\",\"role\":\"USER\"}'
```

**Respuesta esperada:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### 2. Hacer Login

```powershell
curl.exe -X POST http://localhost:8080/api/auth/login `
  -H "Content-Type: application/json" `
  -d '{\"email\":\"maria@gmail.com\",\"password\":\"maria123\"}'
```

**⚠️ IMPORTANTE:** Guarda el token que recibes. Lo necesitarás para todos los siguientes requests.

**Variable de entorno (opcional pero recomendado):**
```powershell
$TOKEN = "TU_TOKEN_AQUI"
```

---

### 3. Crear Categorías

```powershell
# Categoría 1: Electrónica
curl.exe -X POST http://localhost:8080/api/categorias `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"nombre\":\"Electrónica\"}'

# Categoría 2: Ropa
curl.exe -X POST http://localhost:8080/api/categorias `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"nombre\":\"Ropa\"}'

# Categoría 3: Hogar
curl.exe -X POST http://localhost:8080/api/categorias `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"nombre\":\"Hogar\"}'
```

**Ver todas las categorías:**
```powershell
curl.exe -X GET http://localhost:8080/api/categorias `
  -H "Authorization: Bearer $TOKEN"
```

---

### 4. Crear Productos

```powershell
# Producto 1: Laptop (con categoría Electrónica)
curl.exe -X POST http://localhost:8080/api/productos `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"nombre\":\"Laptop Dell XPS 15\",\"descripcion\":\"Laptop Dell XPS 15 con 16GB RAM\",\"precio\":1200.50,\"categoriasIds\":[1]}'

# Producto 2: iPhone
curl.exe -X POST http://localhost:8080/api/productos `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"nombre\":\"iPhone 15 Pro\",\"descripcion\":\"Apple iPhone 15 Pro 256GB\",\"precio\":1499.99,\"categoriasIds\":[1]}'

# Producto 3: Camiseta (con categoría Ropa)
curl.exe -X POST http://localhost:8080/api/productos `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"nombre\":\"Camiseta Nike\",\"descripcion\":\"Camiseta deportiva Nike Dri-FIT\",\"precio\":45.00,\"categoriasIds\":[2]}'

# Producto 4: Lámpara (con categoría Hogar)
curl.exe -X POST http://localhost:8080/api/productos `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"nombre\":\"Lámpara LED\",\"descripcion\":\"Lámpara de escritorio LED regulable\",\"precio\":29.99,\"categoriasIds\":[3]}'
```

**Ver todos los productos:**
```powershell
curl.exe -X GET http://localhost:8080/api/productos `
  -H "Authorization: Bearer $TOKEN"
```

---

### 5. Actualizar un Producto

```powershell
# Cambiar el precio de la Laptop (ID 1)
curl.exe -X PUT http://localhost:8080/api/productos/1 `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"precio\":1099.99}'

# Actualizar nombre y descripción del iPhone (ID 2)
curl.exe -X PUT http://localhost:8080/api/productos/2 `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"nombre\":\"iPhone 15 Pro Max\",\"descripcion\":\"Apple iPhone 15 Pro Max 512GB\",\"precio\":1699.99}'
```

---

### 6. Agregar Categoría Adicional a un Producto

```powershell
# Agregar categoría "Hogar" (ID 3) al producto Laptop (ID 1)
# Por ejemplo, una laptop para oficina en casa
curl.exe -X POST http://localhost:8080/api/productos/1/categorias/3 `
  -H "Authorization: Bearer $TOKEN"
```

**Verificar el producto:**
```powershell
curl.exe -X GET http://localhost:8080/api/productos/1 `
  -H "Authorization: Bearer $TOKEN"
```

---

### 7. Crear Pedidos

```powershell
# Pedido 1: Compra de laptops
curl.exe -X POST http://localhost:8080/api/pedidos `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"detalle\":\"2 Laptops Dell XPS 15 para la oficina\",\"usuarioId\":1}'

# Pedido 2: Compra de iPhone
curl.exe -X POST http://localhost:8080/api/pedidos `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"detalle\":\"1 iPhone 15 Pro Max color negro\",\"usuarioId\":1}'

# Pedido 3: Compra de ropa
curl.exe -X POST http://localhost:8080/api/pedidos `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"detalle\":\"5 Camisetas Nike talla M\",\"usuarioId\":1}'
```

**Ver todos los pedidos:**
```powershell
curl.exe -X GET http://localhost:8080/api/pedidos `
  -H "Authorization: Bearer $TOKEN"
```

**Ver pedidos de un usuario específico (usuario 1):**
```powershell
curl.exe -X GET http://localhost:8080/api/pedidos/usuario/1 `
  -H "Authorization: Bearer $TOKEN"
```

---

### 8. Actualizar un Pedido

```powershell
# Cambiar el detalle del pedido 1
curl.exe -X PUT http://localhost:8080/api/pedidos/1 `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"detalle\":\"3 Laptops Dell XPS 15 para la oficina (cambio de cantidad)\"}'
```

---

### 9. Ver Información de Usuarios

```powershell
# Ver todos los usuarios
curl.exe -X GET http://localhost:8080/api/usuarios `
  -H "Authorization: Bearer $TOKEN"

# Ver usuario por ID
curl.exe -X GET http://localhost:8080/api/usuarios/1 `
  -H "Authorization: Bearer $TOKEN"
```

---

### 10. Eliminar Recursos

```powershell
# Eliminar un pedido
curl.exe -X DELETE http://localhost:8080/api/pedidos/3 `
  -H "Authorization: Bearer $TOKEN"

# Eliminar un producto
curl.exe -X DELETE http://localhost:8080/api/productos/4 `
  -H "Authorization: Bearer $TOKEN"

# Eliminar una categoría
curl.exe -X DELETE http://localhost:8080/api/categorias/3 `
  -H "Authorization: Bearer $TOKEN"
```

---

## 🔍 Casos de Prueba de Validaciones

### Error: Producto no encontrado
```powershell
curl.exe -X GET http://localhost:8080/api/productos/999 `
  -H "Authorization: Bearer $TOKEN"
```

**Respuesta esperada (404):**
```json
{
  "timestamp": "2025-10-06T...",
  "status": 404,
  "error": "Not Found",
  "message": "Producto no encontrado con ID: 999"
}
```

### Error: Precio negativo
```powershell
curl.exe -X POST http://localhost:8080/api/productos `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"nombre\":\"Producto Test\",\"descripcion\":\"Test\",\"precio\":-100,\"categoriasIds\":[]}'
```

**Respuesta esperada (400):**
```json
{
  "timestamp": "2025-10-06T...",
  "status": 400,
  "error": "Bad Request",
  "message": "El precio no puede ser negativo"
}
```

### Error: Categoría duplicada
```powershell
curl.exe -X POST http://localhost:8080/api/categorias `
  -H "Content-Type: application/json" `
  -H "Authorization: Bearer $TOKEN" `
  -d '{\"nombre\":\"Electrónica\"}'
```

**Respuesta esperada (409):**
```json
{
  "timestamp": "2025-10-06T...",
  "status": 409,
  "error": "Conflict",
  "message": "Ya existe una categoría con el nombre: Electrónica"
}
```

---

## 🎯 Script Completo de Prueba (Copy-Paste)

```powershell
# 1. Registrar usuario
$response = curl.exe -X POST http://localhost:8080/api/auth/register -H "Content-Type: application/json" -d '{\"nombre\":\"Test\",\"apellido\":\"User\",\"email\":\"test@test.com\",\"password\":\"test123\",\"role\":\"USER\"}' | ConvertFrom-Json
$TOKEN = $response.token

# 2. Crear categorías
curl.exe -X POST http://localhost:8080/api/categorias -H "Content-Type: application/json" -H "Authorization: Bearer $TOKEN" -d '{\"nombre\":\"Electronics\"}'
curl.exe -X POST http://localhost:8080/api/categorias -H "Content-Type: application/json" -H "Authorization: Bearer $TOKEN" -d '{\"nombre\":\"Clothing\"}'

# 3. Crear productos
curl.exe -X POST http://localhost:8080/api/productos -H "Content-Type: application/json" -H "Authorization: Bearer $TOKEN" -d '{\"nombre\":\"MacBook Pro\",\"descripcion\":\"Apple MacBook Pro 16\",\"precio\":2499.99,\"categoriasIds\":[1]}'

# 4. Ver productos
curl.exe -X GET http://localhost:8080/api/productos -H "Authorization: Bearer $TOKEN"

# 5. Crear pedido
curl.exe -X POST http://localhost:8080/api/pedidos -H "Content-Type: application/json" -H "Authorization: Bearer $TOKEN" -d '{\"detalle\":\"1 MacBook Pro\",\"usuarioId\":1}'

# 6. Ver pedidos
curl.exe -X GET http://localhost:8080/api/pedidos -H "Authorization: Bearer $TOKEN"

Write-Host "✅ Prueba completada!"
```

---

## 📊 Orden Recomendado de Pruebas

1. ✅ **Autenticación** (Register → Login)
2. ✅ **Categorías** (Create → List)
3. ✅ **Productos** (Create con categorías → List → Update)
4. ✅ **Pedidos** (Create → List → Filter by User)
5. ✅ **Relaciones** (Add/Remove categorías de productos)
6. ✅ **Validaciones** (Probar errores)
7. ✅ **Eliminación** (Delete recursos)

---

## 💡 Tips

1. **Usar Postman**: Más fácil que CURL para testing manual
2. **Guardar el token**: En variable de entorno o en Postman
3. **Verificar IDs**: Los IDs auto-incrementan desde 1
4. **Base de datos H2**: Puedes ver los datos en http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:file:./data/ecommerce`
   - User: `sa`
   - Password: (dejar en blanco)

---

## 🐛 Troubleshooting

**Error: "Could not find or load main class"**
```bash
mvn clean install
mvn spring-boot:run
```

**Error: "Port 8080 already in use"**
```bash
# Cambiar puerto en application.properties
server.port=8081
```

**Error: "Unauthorized"**
- Verificar que el token esté correcto
- Verificar que incluyas "Bearer " antes del token
- El token puede expirar después de 24 horas

---

¡Listo para probar! 🚀
