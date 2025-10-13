# 📁 Ejemplos JSON para Postman

Esta carpeta contiene **26 archivos JSON** listos para copiar y pegar en Postman.

## 📋 Índice de Archivos

### 🔐 Autenticación (01-02)
- `01-register-user1.json` → **POST** `http://localhost:8080/api/auth/register`
- `01-register-user2.json` → **POST** `http://localhost:8080/api/auth/register`
- `01-register-admin.json` → **POST** `http://localhost:8080/api/auth/register`
- `02-login-user.json` → **POST** `http://localhost:8080/api/auth/login`

### 📦 Categorías (03)
- `03-categoria-electronica.json` → **POST** `http://localhost:8080/api/categorias`
- `03-categoria-ropa.json` → **POST** `http://localhost:8080/api/categorias`
- `03-categoria-hogar.json` → **POST** `http://localhost:8080/api/categorias`
- `03-categoria-deportes.json` → **POST** `http://localhost:8080/api/categorias`
- `03-categoria-libros.json` → **POST** `http://localhost:8080/api/categorias`

### 🛍️ Productos (04-05)
**Crear Productos:**
- `04-producto-laptop.json` → **POST** `http://localhost:8080/api/productos`
- `04-producto-iphone.json` → **POST** `http://localhost:8080/api/productos`
- `04-producto-macbook.json` → **POST** `http://localhost:8080/api/productos`
- `04-producto-camiseta.json` → **POST** `http://localhost:8080/api/productos`
- `04-producto-zapatillas.json` → **POST** `http://localhost:8080/api/productos`
- `04-producto-mesa.json` → **POST** `http://localhost:8080/api/productos`
- `04-producto-bicicleta.json` → **POST** `http://localhost:8080/api/productos`
- `04-producto-libro.json` → **POST** `http://localhost:8080/api/productos`

**Actualizar Productos:**
- `05-update-precio.json` → **PUT** `http://localhost:8080/api/productos/{id}`
- `05-update-producto-completo.json` → **PUT** `http://localhost:8080/api/productos/{id}`

### 📋 Pedidos (06-07)
**Crear Pedidos:**
- `06-pedido-laptop.json` → **POST** `http://localhost:8080/api/pedidos`
- `06-pedido-iphone.json` → **POST** `http://localhost:8080/api/pedidos`
- `06-pedido-empresarial.json` → **POST** `http://localhost:8080/api/pedidos`
- `06-pedido-ropa.json` → **POST** `http://localhost:8080/api/pedidos`

**Actualizar Pedidos:**
- `07-update-pedido.json` → **PUT** `http://localhost:8080/api/pedidos/{id}`

### 🧪 Tests y Validaciones (08)
- `08-test-precio-negativo-ERROR.json` → **POST** `http://localhost:8080/api/productos`
- `08-test-multiples-categorias.json` → **POST** `http://localhost:8080/api/productos`

---

## 🚀 Cómo Usar en Postman

### Método 1: Copiar y Pegar
1. Abrir Postman
2. Crear un nuevo request
3. Seleccionar método HTTP (POST, PUT, etc.)
4. Ir a la pestaña **Body**
5. Seleccionar **raw** y **JSON**
6. Abrir el archivo `.json` y copiar el contenido
7. Pegar en Postman
8. Enviar request

### Método 2: Importar Colección
1. Usar la colección: `E-Commerce-API.postman_collection.json`
2. Los ejemplos ya están pre-cargados
3. Solo necesitas ejecutarlos en orden

---

## 📝 Orden Recomendado de Ejecución

### Paso 1: Autenticación ⚠️ NO REQUIERE TOKEN
```
1. POST http://localhost:8080/api/auth/register
   Body: 01-register-user1.json
   
2. POST http://localhost:8080/api/auth/login
   Body: 02-login-user.json
   → ⚠️ IMPORTANTE: Guardar el token JWT de la respuesta
```

### Paso 2: Crear Categorías 🔒 REQUIERE TOKEN
```
Header: Authorization: Bearer {tu-token-aquí}

3. POST http://localhost:8080/api/categorias
   Body: 03-categoria-electronica.json
   
4. POST http://localhost:8080/api/categorias
   Body: 03-categoria-ropa.json
   
5. POST http://localhost:8080/api/categorias
   Body: 03-categoria-hogar.json
   
6. POST http://localhost:8080/api/categorias
   Body: 03-categoria-deportes.json
   
7. POST http://localhost:8080/api/categorias
   Body: 03-categoria-libros.json
```

### Paso 3: Crear Productos 🔒 REQUIERE TOKEN
```
Header: Authorization: Bearer {tu-token-aquí}

8.  POST http://localhost:8080/api/productos
    Body: 04-producto-laptop.json
    
9.  POST http://localhost:8080/api/productos
    Body: 04-producto-iphone.json
    
10. POST http://localhost:8080/api/productos
    Body: 04-producto-camiseta.json
    
11. POST http://localhost:8080/api/productos
    Body: 04-producto-zapatillas.json
    
... (usar todos los archivos 04-producto-*.json)
```

### Paso 4: Verificar 🔒 REQUIERE TOKEN
```
Header: Authorization: Bearer {tu-token-aquí}

GET http://localhost:8080/api/categorias
GET http://localhost:8080/api/productos
```

### Paso 5: Crear Pedidos 🔒 REQUIERE TOKEN
```
Header: Authorization: Bearer {tu-token-aquí}

12. POST http://localhost:8080/api/pedidos
    Body: 06-pedido-laptop.json
    
13. POST http://localhost:8080/api/pedidos
    Body: 06-pedido-iphone.json
    
... (usar todos los archivos 06-pedido-*.json)
```

### Paso 6: Actualizar 🔒 REQUIERE TOKEN
```
Header: Authorization: Bearer {tu-token-aquí}

14. PUT http://localhost:8080/api/productos/1
    Body: 05-update-precio.json
    
15. PUT http://localhost:8080/api/pedidos/1
    Body: 07-update-pedido.json
```

### Paso 7: Probar Validaciones 🔒 REQUIERE TOKEN
```
Header: Authorization: Bearer {tu-token-aquí}

16. POST http://localhost:8080/api/productos
    Body: 08-test-precio-negativo-ERROR.json
    → ❌ Debe dar error 400 (precio negativo no permitido)
    
17. POST http://localhost:8080/api/productos
    Body: 08-test-multiples-categorias.json
    → ✅ Debe funcionar correctamente
```

---

## ⚙️ Configuración de Postman

### Variables de Colección
En Postman, configurar estas variables:
```
baseUrl = http://localhost:8080
token = (se configura automáticamente)
```

### Headers Necesarios
Para todos los requests autenticados:
```
Authorization: Bearer {{token}}
Content-Type: application/json
```

### Script para Guardar Token Automáticamente
En el request de Login, pestaña **Tests**:
```javascript
if (pm.response.code === 200) {
    const jsonData = pm.response.json();
    pm.collectionVariables.set('token', jsonData.token);
    console.log('✅ Token guardado:', jsonData.token);
}
```

---

## 🎯 Mapeo de Endpoints

| Archivo | Método | Endpoint Completo |
|---------|--------|-------------------|
| 01-register-* | POST | `http://localhost:8080/api/auth/register` |
| 02-login-* | POST | `http://localhost:8080/api/auth/login` |
| 03-categoria-* | POST | `http://localhost:8080/api/categorias` |
| 04-producto-* | POST | `http://localhost:8080/api/productos` |
| 05-update-* | PUT | `http://localhost:8080/api/productos/{id}` |
| 06-pedido-* | POST | `http://localhost:8080/api/pedidos` |
| 07-update-* | PUT | `http://localhost:8080/api/pedidos/{id}` |
| 08-test-* | POST | `http://localhost:8080/api/productos` |

---

## 💡 Tips

### Para Testing Rápido
1. Usar la colección Postman pre-configurada
2. Ejecutar en orden: Register → Login → Categorías → Productos → Pedidos
3. El token se guarda automáticamente

### Para Testing Manual
1. Copiar contenido de archivos JSON
2. Pegar en Postman Body (raw/JSON)
3. Ajustar IDs según tu base de datos

### IDs de Referencia
Si sigues el orden recomendado:
- Categorías: 1=Electrónica, 2=Ropa, 3=Hogar, 4=Deportes, 5=Libros
- Usuarios: 1=Juan, 2=María, 3=Admin
- Productos: Empiezan desde 1
- Pedidos: Empiezan desde 1

---

## ⚠️ Casos de Error Esperados

### Debe Fallar (Error 400)
```
POST http://localhost:8080/api/productos
Body: 08-test-precio-negativo-ERROR.json
→ Error: Precio negativo no permitido
```

### Debe Fallar (Error 404)
```
GET http://localhost:8080/api/productos/999
→ Error: Producto no encontrado
```

### Debe Fallar (Error 409)
```
POST http://localhost:8080/api/categorias
Body: 03-categoria-electronica.json (segunda vez)
→ Error: Categoría duplicada
```

---

## 📊 Estadísticas

- **Total archivos**: 26 JSON
- **Autenticación**: 4 archivos
- **Categorías**: 5 archivos
- **Productos**: 10 archivos
- **Pedidos**: 5 archivos
- **Tests**: 2 archivos

---

## 🔄 Actualizar IDs

Si necesitas cambiar IDs en los JSONs:

**Productos:** Cambiar `categoriasIds: [1]` según tus categorías
**Pedidos:** Cambiar `usuarioId: 1` según tu usuario

---

## ✅ Checklist de Prueba Completa

- [ ] Registrar 2 usuarios
- [ ] Login con usuario 1
- [ ] Crear 5 categorías
- [ ] Crear 8 productos
- [ ] Verificar que productos tienen categorías
- [ ] Crear 4 pedidos
- [ ] Actualizar 1 producto
- [ ] Actualizar 1 pedido
- [ ] Probar precio negativo (debe fallar)
- [ ] Probar producto con 2 categorías
- [ ] GET todos los recursos
- [ ] DELETE algunos recursos

---

¡Listo para probar todos los endpoints! 🚀

**Nota:** Asegúrate de que la aplicación esté ejecutándose:
```bash
mvn spring-boot:run
```
