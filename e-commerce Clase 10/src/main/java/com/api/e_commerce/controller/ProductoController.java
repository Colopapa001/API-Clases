package com.api.e_commerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.api.e_commerce.dto.ProductoDTO;
import com.api.e_commerce.dto.ProductoUpdateDTO;
import com.api.e_commerce.service.ProductoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {
    
    private final ProductoService productoService;

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> getAllProductos() {
        List<ProductoDTO> productos = productoService.getAllProductos();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> getProductoById(@PathVariable Long id) {
        ProductoDTO producto = productoService.getProductoById(id);
        return ResponseEntity.ok(producto);
    }

    @PostMapping
    public ResponseEntity<ProductoDTO> createProducto(@RequestBody ProductoDTO productoDTO) {
        ProductoDTO nuevoProducto = productoService.createProducto(productoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> updateProducto(
            @PathVariable Long id, 
            @RequestBody ProductoUpdateDTO productoDTO) {
        ProductoDTO productoActualizado = productoService.updateProducto(id, productoDTO);
        return ResponseEntity.ok(productoActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
        productoService.deleteProducto(id);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/{productoId}/categorias/{categoriaId}")
    public ResponseEntity<ProductoDTO> addCategoriaToProducto(
            @PathVariable Long productoId,
            @PathVariable Long categoriaId) {
        ProductoDTO producto = productoService.addCategoriaToProducto(productoId, categoriaId);
        return ResponseEntity.ok(producto);
    }
    
    @DeleteMapping("/{productoId}/categorias/{categoriaId}")
    public ResponseEntity<ProductoDTO> removeCategoriaFromProducto(
            @PathVariable Long productoId,
            @PathVariable Long categoriaId) {
        ProductoDTO producto = productoService.removeCategoriaFromProducto(productoId, categoriaId);
        return ResponseEntity.ok(producto);
    }
}
