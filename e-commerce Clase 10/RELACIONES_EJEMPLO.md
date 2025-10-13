# Relaciones JPA - Ejemplo E-commerce

## Estructura de Relaciones

```
Usuario (1) -------- (N) Pedido
   |                      |
   |                      |
   (1)                   (N)
   |                      |
Direccion            PedidoItem
                          |
                         (N)
                          |
                    Producto (N) -------- (N) Categoria
```

## Código de Ejemplo

### Usuario.java
```java
@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    private String email;
    
    // Un usuario tiene UNA dirección
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "direccion_id")
    private Direccion direccion;
    
    // Un usuario puede tener MUCHOS pedidos
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<Pedido> pedidos = new ArrayList<>();
}
```

### Pedido.java
```java
@Entity
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private LocalDateTime fecha;
    private String estado;
    
    // Muchos pedidos pertenecen a UN usuario
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
    
    // Un pedido puede tener MUCHOS items
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<PedidoItem> items = new ArrayList<>();
}
```

### Producto.java
```java
@Entity
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    private Double precio;
    private Integer stock;
    
    // Un producto puede estar en MUCHAS categorías
    @ManyToMany
    @JoinTable(
        name = "producto_categoria",
        joinColumns = @JoinColumn(name = "producto_id"),
        inverseJoinColumns = @JoinColumn(name = "categoria_id")
    )
    private List<Categoria> categorias = new ArrayList<>();
}
```

### Categoria.java
```java
@Entity
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    
    // Una categoría puede tener MUCHOS productos
    @ManyToMany(mappedBy = "categorias")
    private List<Producto> productos = new ArrayList<>();
}
```

## Tablas Resultantes en MySQL

1. **usuarios** (id, nombre, email, direccion_id)
2. **direcciones** (id, calle, ciudad, cp, pais)
3. **pedidos** (id, fecha, estado, usuario_id)
4. **productos** (id, nombre, precio, stock)
5. **categorias** (id, nombre)
6. **producto_categoria** (producto_id, categoria_id) -- Tabla intermedia
7. **pedido_items** (id, pedido_id, producto_id, cantidad, precio)

## Reglas Importantes

1. **@OneToMany siempre va con @ManyToOne** en el otro lado
2. **mappedBy** solo en el lado inverso (no dueño)
3. **@JoinColumn** solo en el lado dueño
4. **@ManyToMany** necesita tabla intermedia
5. **cascade** propaga operaciones (PERSIST, REMOVE, etc.)