# 📋 EJEMPLOS JSON PARA POSTMAN

## 🔐 AUTENTICACIÓN

### 1. Register User (POST /api/auth/register)
```json
{
  "nombre": "Juan",
  "apellido": "Pérez",
  "email": "juan@example.com",
  "password": "password123",
  "role": "USER"
}
```

```json
{
  "nombre": "María",
  "apellido": "García",
  "email": "maria@example.com",
  "password": "maria123",
  "role": "USER"
}
```

```json
{
  "nombre": "Admin",
  "apellido": "Sistema",
  "email": "admin@example.com",
  "password": "admin123",
  "role": "ADMIN"
}
```

### 2. Login (POST /api/auth/login)
```json
{
  "email": "juan@example.com",
  "password": "password123"
}
```

```json
{
  "email": "maria@example.com",
  "password": "maria123"
}
```

---

## 📦 CATEGORÍAS

### 3. Create Categoria (POST /api/categorias)

**Categoría: Electrónica**
```json
{
  "nombre": "Electrónica"
}
```

**Categoría: Ropa**
```json
{
  "nombre": "Ropa"
}
```

**Categoría: Hogar**
```json
{
  "nombre": "Hogar"
}
```

**Categoría: Deportes**
```json
{
  "nombre": "Deportes"
}
```

**Categoría: Libros**
```json
{
  "nombre": "Libros"
}
```

**Categoría: Juguetes**
```json
{
  "nombre": "Juguetes"
}
```

### 4. Update Categoria (PUT /api/categorias/{id})

**Actualizar nombre**
```json
{
  "nombre": "Electrónica y Tecnología"
}
```

```json
{
  "nombre": "Ropa y Accesorios"
}
```

---

## 🛍️ PRODUCTOS

### 5. Create Producto (POST /api/productos)

**Producto 1: Laptop (con categoría Electrónica - ID: 1)**
```json
{
  "nombre": "Laptop Dell XPS 15",
  "descripcion": "Laptop Dell XPS 15 con procesador Intel Core i7, 16GB RAM, 512GB SSD",
  "precio": 1299.99,
  "categoriasIds": [1]
}
```

**Producto 2: iPhone**
```json
{
  "nombre": "iPhone 15 Pro Max",
  "descripcion": "Apple iPhone 15 Pro Max 256GB, Titanio Negro, 5G",
  "precio": 1499.99,
  "categoriasIds": [1]
}
```

**Producto 3: MacBook**
```json
{
  "nombre": "MacBook Pro 16",
  "descripcion": "MacBook Pro 16 pulgadas, M3 Pro, 18GB RAM, 512GB SSD",
  "precio": 2499.99,
  "categoriasIds": [1]
}
```

**Producto 4: Camiseta (con categoría Ropa - ID: 2)**
```json
{
  "nombre": "Camiseta Nike Dri-FIT",
  "descripcion": "Camiseta deportiva Nike Dri-FIT, manga corta, color negro",
  "precio": 45.00,
  "categoriasIds": [2]
}
```

**Producto 5: Zapatillas (con categorías Ropa y Deportes - IDs: 2, 4)**
```json
{
  "nombre": "Zapatillas Adidas Ultraboost",
  "descripcion": "Zapatillas Adidas Ultraboost 22, para running, color blanco/negro",
  "precio": 180.00,
  "categoriasIds": [2, 4]
}
```

**Producto 6: Mesa (con categoría Hogar - ID: 3)**
```json
{
  "nombre": "Mesa de Comedor IKEA",
  "descripcion": "Mesa de comedor IKEA modelo INGATORP, extensible, madera maciza",
  "precio": 299.99,
  "categoriasIds": [3]
}
```

**Producto 7: Lámpara**
```json
{
  "nombre": "Lámpara LED de Escritorio",
  "descripcion": "Lámpara de escritorio LED regulable, 3 modos de luz, USB recargable",
  "precio": 39.99,
  "categoriasIds": [3]
}
```

**Producto 8: Bicicleta (con categoría Deportes - ID: 4)**
```json
{
  "nombre": "Bicicleta Mountain Bike",
  "descripcion": "Bicicleta de montaña, 21 velocidades, frenos de disco, aluminio",
  "precio": 599.99,
  "categoriasIds": [4]
}
```

**Producto 9: Libro (con categoría Libros - ID: 5)**
```json
{
  "nombre": "Clean Code - Robert Martin",
  "descripcion": "Libro Clean Code: A Handbook of Agile Software Craftsmanship",
  "precio": 35.00,
  "categoriasIds": [5]
}
```

**Producto 10: LEGO (con categoría Juguetes - ID: 6)**
```json
{
  "nombre": "LEGO Star Wars Halcón Milenario",
  "descripcion": "Set LEGO Star Wars Halcón Milenario, 7541 piezas, modelo 75192",
  "precio": 849.99,
  "categoriasIds": [6]
}
```

**Producto sin categorías**
```json
{
  "nombre": "Producto de Prueba",
  "descripcion": "Este es un producto sin categorías para testing",
  "precio": 10.00,
  "categoriasIds": []
}
```

### 6. Update Producto (PUT /api/productos/{id})

**Actualizar solo precio**
```json
{
  "precio": 1199.99
}
```

**Actualizar nombre y descripción**
```json
{
  "nombre": "Laptop Dell XPS 15 Plus",
  "descripcion": "Laptop Dell XPS 15 Plus con procesador Intel Core i9, 32GB RAM, 1TB SSD"
}
```

**Actualizar todo incluyendo categorías**
```json
{
  "nombre": "iPhone 15 Pro Max",
  "descripcion": "Apple iPhone 15 Pro Max 512GB, Titanio Azul, 5G, nueva versión",
  "precio": 1699.99,
  "categoriasIds": [1]
}
```

**Agregar más categorías**
```json
{
  "nombre": "Zapatillas Adidas Ultraboost",
  "categoriasIds": [2, 4]
}
```

---

## 📋 PEDIDOS

### 7. Create Pedido (POST /api/pedidos)

**Pedido 1: Compra de laptop**
```json
{
  "detalle": "Pedido de 1 Laptop Dell XPS 15 para trabajo remoto",
  "usuarioId": 1
}
```

**Pedido 2: Compra de iPhone**
```json
{
  "detalle": "1 iPhone 15 Pro Max color Titanio Negro, con funda protectora",
  "usuarioId": 1
}
```

**Pedido 3: Compra múltiple**
```json
{
  "detalle": "Pedido empresarial: 5 Laptops Dell XPS 15 y 5 iPhones para equipo de desarrollo",
  "usuarioId": 1
}
```

**Pedido 4: Compra de ropa**
```json
{
  "detalle": "3 Camisetas Nike Dri-FIT talla M y 1 par de Zapatillas Adidas talla 42",
  "usuarioId": 2
}
```

**Pedido 5: Compra de muebles**
```json
{
  "detalle": "1 Mesa de comedor IKEA con 4 sillas, entrega el sábado por la mañana",
  "usuarioId": 2
}
```

**Pedido 6: Regalo**
```json
{
  "detalle": "Set LEGO Star Wars para regalo de cumpleaños, envolver para regalo",
  "usuarioId": 1
}
```

**Pedido 7: Compra deportiva**
```json
{
  "detalle": "1 Bicicleta Mountain Bike color azul con casco y guantes incluidos",
  "usuarioId": 2
}
```

### 8. Update Pedido (PUT /api/pedidos/{id})

**Actualizar detalle**
```json
{
  "detalle": "Pedido de 2 Laptops Dell XPS 15 para trabajo remoto (cantidad actualizada)"
}
```

**Actualizar detalle con instrucciones**
```json
{
  "detalle": "1 iPhone 15 Pro Max color Titanio Negro, con funda protectora y protector de pantalla, entrega urgente"
}
```

**Cambiar usuario (si necesario)**
```json
{
  "detalle": "Pedido transferido a otro usuario",
  "usuarioId": 2
}
```

---

## 🧪 CASOS DE PRUEBA PARA VALIDACIONES

### Probar Error: Precio Negativo (debe fallar)
```json
{
  "nombre": "Producto con Precio Negativo",
  "descripcion": "Este producto debe generar error",
  "precio": -100.00,
  "categoriasIds": []
}
```

### Probar Error: Categoría Duplicada (debe fallar en segundo intento)
```json
{
  "nombre": "Electrónica"
}
```

### Probar: Precio en cero (debe funcionar)
```json
{
  "nombre": "Producto Gratis",
  "descripcion": "Producto promocional sin costo",
  "precio": 0.00,
  "categoriasIds": []
}
```

### Probar: Producto con múltiples categorías
```json
{
  "nombre": "Smartwatch Deportivo",
  "descripcion": "Smartwatch con GPS, monitor cardíaco, resistente al agua",
  "precio": 299.99,
  "categoriasIds": [1, 4]
}
```

### Probar: Pedido sin detalle (debe fallar si hay validación)
```json
{
  "detalle": "",
  "usuarioId": 1
}
```

---

## 📊 DATOS COMPLETOS PARA SCENARIO TESTING

### Escenario Completo: Tienda Online

**Paso 1: Registrar 3 usuarios**
```json
// Usuario 1
{
  "nombre": "Carlos",
  "apellido": "Rodríguez",
  "email": "carlos@tienda.com",
  "password": "carlos123",
  "role": "USER"
}

// Usuario 2
{
  "nombre": "Ana",
  "apellido": "Martínez",
  "email": "ana@tienda.com",
  "password": "ana123",
  "role": "USER"
}

// Usuario Admin
{
  "nombre": "Admin",
  "apellido": "Principal",
  "email": "admin@tienda.com",
  "password": "admin123",
  "role": "ADMIN"
}
```

**Paso 2: Crear 6 categorías**
```json
{"nombre": "Electrónica"}
{"nombre": "Ropa"}
{"nombre": "Hogar"}
{"nombre": "Deportes"}
{"nombre": "Libros"}
{"nombre": "Juguetes"}
```

**Paso 3: Crear 10 productos variados**
(Usar los ejemplos de arriba)

**Paso 4: Crear 5 pedidos**
(Usar los ejemplos de arriba)

**Paso 5: Actualizar productos y pedidos**
(Usar los ejemplos de actualización)

---

## 💡 TIPS PARA POSTMAN

### Variables a configurar en Postman:
```
baseUrl = http://localhost:8080
token = (se configura automáticamente después del login)
```

### En el request de Login, agregar este script en "Tests":
```javascript
if (pm.response.code === 200) {
    const jsonData = pm.response.json();
    pm.collectionVariables.set('token', jsonData.token);
    console.log('Token guardado:', jsonData.token);
}
```

### Headers para requests autenticados:
```
Authorization: Bearer {{token}}
Content-Type: application/json
```

---

## ✅ CHECKLIST DE PRUEBAS

- [ ] Register 2-3 usuarios
- [ ] Login con cada usuario
- [ ] Crear 5-6 categorías
- [ ] Crear 8-10 productos
- [ ] Asignar categorías a productos
- [ ] Crear 5 pedidos
- [ ] Actualizar productos
- [ ] Actualizar pedidos
- [ ] Probar validaciones (precio negativo, etc.)
- [ ] Eliminar recursos
- [ ] Probar errores 404

¡Listo para copiar y pegar en Postman! 🚀
