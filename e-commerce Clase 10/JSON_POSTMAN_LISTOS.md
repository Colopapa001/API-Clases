# 🎉 ARCHIVOS JSON CREADOS PARA POSTMAN

## ✅ **26 archivos JSON** listos para usar

### 📂 Ubicación
```
e-commerce/postman-examples/
```

---

## 📋 Lista Completa de Archivos

### 🔐 AUTENTICACIÓN (4 archivos)

1. **01-register-user1.json**
   - Usuario: Juan Pérez
   - Email: juan@example.com
   - Role: USER

2. **01-register-user2.json**
   - Usuario: María García
   - Email: maria@example.com
   - Role: USER

3. **01-register-admin.json**
   - Usuario: Admin Sistema
   - Email: admin@example.com
   - Role: ADMIN

4. **02-login-user.json**
   - Login de Juan Pérez
   - Retorna JWT token

---

### 📦 CATEGORÍAS (5 archivos)

5. **03-categoria-electronica.json** → "Electrónica"
6. **03-categoria-ropa.json** → "Ropa"
7. **03-categoria-hogar.json** → "Hogar"
8. **03-categoria-deportes.json** → "Deportes"
9. **03-categoria-libros.json** → "Libros"

---

### 🛍️ PRODUCTOS (10 archivos)

#### Crear Productos (8 archivos)
10. **04-producto-laptop.json**
    - Laptop Dell XPS 15 - $1,299.99
    - Categoría: Electrónica [1]

11. **04-producto-iphone.json**
    - iPhone 15 Pro Max - $1,499.99
    - Categoría: Electrónica [1]

12. **04-producto-macbook.json**
    - MacBook Pro 16" - $2,499.99
    - Categoría: Electrónica [1]

13. **04-producto-camiseta.json**
    - Camiseta Nike Dri-FIT - $45.00
    - Categoría: Ropa [2]

14. **04-producto-zapatillas.json**
    - Zapatillas Adidas Ultraboost - $180.00
    - Categorías: Ropa [2], Deportes [4]

15. **04-producto-mesa.json**
    - Mesa de Comedor IKEA - $299.99
    - Categoría: Hogar [3]

16. **04-producto-bicicleta.json**
    - Bicicleta Mountain Bike - $599.99
    - Categoría: Deportes [4]

17. **04-producto-libro.json**
    - Clean Code (Robert Martin) - $35.00
    - Categoría: Libros [5]

#### Actualizar Productos (2 archivos)
18. **05-update-precio.json**
    - Actualizar solo precio → $1,199.99

19. **05-update-producto-completo.json**
    - Actualizar nombre, descripción, precio y categorías

---

### 📋 PEDIDOS (5 archivos)

#### Crear Pedidos (4 archivos)
20. **06-pedido-laptop.json**
    - "1 Laptop Dell XPS 15 para trabajo remoto"
    - Usuario: 1

21. **06-pedido-iphone.json**
    - "1 iPhone 15 Pro Max con funda"
    - Usuario: 1

22. **06-pedido-empresarial.json**
    - "5 Laptops y 5 iPhones para equipo"
    - Usuario: 1

23. **06-pedido-ropa.json**
    - "3 Camisetas Nike y 1 par de Zapatillas"
    - Usuario: 1

#### Actualizar Pedidos (1 archivo)
24. **07-update-pedido.json**
    - Actualizar detalle del pedido

---

### 🧪 TESTS Y VALIDACIONES (2 archivos)

25. **08-test-precio-negativo-ERROR.json**
    - ⚠️ DEBE FALLAR con Error 400
    - Prueba validación de precio negativo

26. **08-test-multiples-categorias.json**
    - ✅ DEBE FUNCIONAR
    - Smartwatch con 2 categorías [1, 4]

---

## 🚀 INICIO RÁPIDO

### Opción 1: Usar Colección Postman (Recomendado)
```
1. Importar: E-Commerce-API.postman_collection.json
2. Todos los ejemplos ya están incluidos
3. Ejecutar en orden
```

### Opción 2: Usar Archivos JSON Individuales
```
1. Abrir Postman
2. Crear nuevo request
3. Seleccionar Body → raw → JSON
4. Copiar contenido del archivo .json
5. Pegar y enviar
```

---

## 📖 GUÍA DE USO

### Paso 1: Iniciar App
```bash
mvn spring-boot:run
```

### Paso 2: Registrar Usuario
```
POST http://localhost:8080/api/auth/register
Body: 01-register-user1.json
```

### Paso 3: Login
```
POST http://localhost:8080/api/auth/login
Body: 02-login-user.json
⚠️ Copiar el token de la respuesta
```

### Paso 4: Configurar Token en Postman
```
Authorization: Bearer {tu-token-aquí}
```

### Paso 5: Crear Recursos
```
Categorías: 03-categoria-*.json
Productos:  04-producto-*.json
Pedidos:    06-pedido-*.json
```

---

## 📊 ESTRUCTURA DE TESTING

### Flujo Completo (26 pasos)
```
✅ Autenticación (4)
   01 → Register user 1
   02 → Register user 2
   03 → Register admin
   04 → Login

✅ Categorías (5)
   05-09 → Crear 5 categorías

✅ Productos (10)
   10-17 → Crear 8 productos
   18-19 → Actualizar productos

✅ Pedidos (5)
   20-23 → Crear 4 pedidos
   24    → Actualizar pedido

✅ Validaciones (2)
   25 → Test error precio negativo
   26 → Test múltiples categorías
```

---

## 💡 TIPS IMPORTANTES

### 1. IDs Automáticos
Si sigues el orden, los IDs serán:
```
Categorías: 1=Electrónica, 2=Ropa, 3=Hogar, 4=Deportes, 5=Libros
Usuarios: 1=Juan, 2=María, 3=Admin
Productos: Empiezan en 1
Pedidos: Empiezan en 1
```

### 2. Token JWT
- Se obtiene en el login
- Válido por 24 horas
- Debe incluirse en header: `Authorization: Bearer {token}`

### 3. Validaciones
- Precio negativo → Error 400
- Categoría duplicada → Error 409
- Recurso no encontrado → Error 404

---

## 📁 ARCHIVOS ADICIONALES

### Documentación Completa
- `POSTMAN_EJEMPLOS.md` - Guía extendida con más ejemplos
- `postman-examples/README.md` - Documentación de la carpeta
- `E-Commerce-API.postman_collection.json` - Colección completa

### Guías de Uso
- `README.md` - Documentación principal del proyecto
- `GUIA_RAPIDA.md` - Tutorial paso a paso
- `API_TESTS_CURL.md` - Alternativa con CURL
- `ENTREGA_FINAL.md` - Resumen del proyecto

---

## ✅ VERIFICACIÓN RÁPIDA

### Lista de archivos creados en postman-examples/:
```
✓ 01-register-user1.json
✓ 01-register-user2.json
✓ 01-register-admin.json
✓ 02-login-user.json
✓ 03-categoria-electronica.json
✓ 03-categoria-ropa.json
✓ 03-categoria-hogar.json
✓ 03-categoria-deportes.json
✓ 03-categoria-libros.json
✓ 04-producto-laptop.json
✓ 04-producto-iphone.json
✓ 04-producto-macbook.json
✓ 04-producto-camiseta.json
✓ 04-producto-zapatillas.json
✓ 04-producto-mesa.json
✓ 04-producto-bicicleta.json
✓ 04-producto-libro.json
✓ 05-update-precio.json
✓ 05-update-producto-completo.json
✓ 06-pedido-laptop.json
✓ 06-pedido-iphone.json
✓ 06-pedido-empresarial.json
✓ 06-pedido-ropa.json
✓ 07-update-pedido.json
✓ 08-test-precio-negativo-ERROR.json
✓ 08-test-multiples-categorias.json
✓ README.md
```

**Total: 27 archivos (26 JSON + 1 README)**

---

## 🎯 CASOS DE USO

### Caso 1: Demo Rápido (10 min)
```
1. Register + Login (2 archivos)
2. Crear 2 categorías (2 archivos)
3. Crear 3 productos (3 archivos)
4. Crear 2 pedidos (2 archivos)
5. Verificar con GET
```

### Caso 2: Testing Completo (30 min)
```
Ejecutar los 26 archivos en orden
+ Probar GET, PUT, DELETE
+ Verificar validaciones
```

### Caso 3: Presentación
```
1. Mostrar estructura de JSONs
2. Ejecutar 5-6 ejemplos clave
3. Demostrar validaciones
4. Mostrar relaciones (categorías en productos)
```

---

## 🏆 RESUMEN FINAL

✅ **26 archivos JSON** listos para copiar/pegar  
✅ **Organizados por número** para seguir orden lógico  
✅ **Datos realistas** (productos, precios, descripciones)  
✅ **Incluye casos de error** para testing de validaciones  
✅ **Documentación completa** en README.md  
✅ **Compatible con colección Postman** existente  

---

## 📞 Cómo Usar Este Archivo

1. **Ver lista completa** → Este archivo
2. **Instrucciones detalladas** → `postman-examples/README.md`
3. **Ejemplos en texto** → `POSTMAN_EJEMPLOS.md`
4. **Importar colección** → `E-Commerce-API.postman_collection.json`

---

🎉 **¡Todo listo para probar en Postman!**

Los archivos están en: `postman-examples/*.json`
