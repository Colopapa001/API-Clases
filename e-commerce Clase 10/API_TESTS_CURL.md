# API E-Commerce - Tests con CURL

## Autenticación

### Registrar Usuario
```bash
curl -X POST http://localhost:8080/api/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"nombre\":\"Juan\",\"apellido\":\"Pérez\",\"email\":\"juan@example.com\",\"password\":\"password123\",\"role\":\"USER\"}"
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"email\":\"juan@example.com\",\"password\":\"password123\"}"
```

Guardar el token JWT de la respuesta para usar en los siguientes requests.

---

## Categorías

### Crear Categoría
```bash
curl -X POST http://localhost:8080/api/categorias ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer TU_TOKEN_JWT" ^
  -d "{\"nombre\":\"Electrónica\"}"
```

```bash
curl -X POST http://localhost:8080/api/categorias ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer TU_TOKEN_JWT" ^
  -d "{\"nombre\":\"Ropa\"}"
```

```bash
curl -X POST http://localhost:8080/api/categorias ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer TU_TOKEN_JWT" ^
  -d "{\"nombre\":\"Hogar\"}"
```

### Obtener Todas las Categorías
```bash
curl -X GET http://localhost:8080/api/categorias ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

### Obtener Categoría por ID
```bash
curl -X GET http://localhost:8080/api/categorias/1 ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

### Actualizar Categoría
```bash
curl -X PUT http://localhost:8080/api/categorias/1 ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer TU_TOKEN_JWT" ^
  -d "{\"nombre\":\"Electrónica y Tecnología\"}"
```

### Eliminar Categoría
```bash
curl -X DELETE http://localhost:8080/api/categorias/3 ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

---

## Productos

### Crear Producto (sin categorías)
```bash
curl -X POST http://localhost:8080/api/productos ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer TU_TOKEN_JWT" ^
  -d "{\"nombre\":\"Laptop Dell\",\"descripcion\":\"Laptop Dell XPS 15\",\"precio\":1200.00,\"categoriasIds\":[]}"
```

### Crear Producto (con categorías)
```bash
curl -X POST http://localhost:8080/api/productos ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer TU_TOKEN_JWT" ^
  -d "{\"nombre\":\"iPhone 15\",\"descripcion\":\"Apple iPhone 15 Pro Max\",\"precio\":1500.00,\"categoriasIds\":[1]}"
```

```bash
curl -X POST http://localhost:8080/api/productos ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer TU_TOKEN_JWT" ^
  -d "{\"nombre\":\"Camiseta Nike\",\"descripcion\":\"Camiseta deportiva Nike\",\"precio\":45.00,\"categoriasIds\":[2]}"
```

### Obtener Todos los Productos
```bash
curl -X GET http://localhost:8080/api/productos ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

### Obtener Producto por ID
```bash
curl -X GET http://localhost:8080/api/productos/1 ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

### Actualizar Producto
```bash
curl -X PUT http://localhost:8080/api/productos/1 ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer TU_TOKEN_JWT" ^
  -d "{\"nombre\":\"Laptop Dell XPS\",\"precio\":1100.00}"
```

### Actualizar Producto (con categorías)
```bash
curl -X PUT http://localhost:8080/api/productos/1 ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer TU_TOKEN_JWT" ^
  -d "{\"nombre\":\"Laptop Dell XPS 15\",\"descripcion\":\"Laptop Dell XPS 15 - Actualizada\",\"precio\":1150.00,\"categoriasIds\":[1]}"
```

### Agregar Categoría a Producto
```bash
curl -X POST http://localhost:8080/api/productos/1/categorias/2 ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

### Eliminar Categoría de Producto
```bash
curl -X DELETE http://localhost:8080/api/productos/1/categorias/2 ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

### Eliminar Producto
```bash
curl -X DELETE http://localhost:8080/api/productos/3 ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

---

## Pedidos

### Crear Pedido
```bash
curl -X POST http://localhost:8080/api/pedidos ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer TU_TOKEN_JWT" ^
  -d "{\"detalle\":\"Pedido de 2 laptops\",\"usuarioId\":1}"
```

```bash
curl -X POST http://localhost:8080/api/pedidos ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer TU_TOKEN_JWT" ^
  -d "{\"detalle\":\"Pedido de 5 camisetas\",\"usuarioId\":1}"
```

### Obtener Todos los Pedidos
```bash
curl -X GET http://localhost:8080/api/pedidos ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

### Obtener Pedido por ID
```bash
curl -X GET http://localhost:8080/api/pedidos/1 ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

### Obtener Pedidos por Usuario
```bash
curl -X GET http://localhost:8080/api/pedidos/usuario/1 ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

### Actualizar Pedido
```bash
curl -X PUT http://localhost:8080/api/pedidos/1 ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer TU_TOKEN_JWT" ^
  -d "{\"detalle\":\"Pedido de 3 laptops (actualizado)\"}"
```

### Eliminar Pedido
```bash
curl -X DELETE http://localhost:8080/api/pedidos/2 ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

---

## Usuarios

### Obtener Todos los Usuarios
```bash
curl -X GET http://localhost:8080/api/usuarios ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

### Obtener Usuario por ID
```bash
curl -X GET http://localhost:8080/api/usuarios/1 ^
  -H "Authorization: Bearer TU_TOKEN_JWT"
```

---

## Notas:
- Reemplaza `TU_TOKEN_JWT` con el token obtenido del endpoint de login
- Los comandos están en formato Windows (usando `^` para continuar líneas)
- Para Linux/Mac, reemplaza `^` con `\`
- Ajusta los IDs según los datos en tu base de datos
