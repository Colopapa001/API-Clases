package com.api.e_commerce.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.e_commerce.dto.ProductoDTO;
import com.api.e_commerce.dto.ProductoUpdateDTO;
import com.api.e_commerce.exception.CategoriaNotFoundException;
import com.api.e_commerce.exception.PrecioNegativoException;
import com.api.e_commerce.exception.ProductoNotFoundException;
import com.api.e_commerce.model.Categoria;
import com.api.e_commerce.model.Producto;
import com.api.e_commerce.repository.CategoriaRepository;
import com.api.e_commerce.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoService {
    
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    @Transactional(readOnly = true)
    public List<ProductoDTO> getAllProductos() {
        return productoRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ProductoDTO getProductoById(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        return convertToDTO(producto);
    }

    @Transactional
    public ProductoDTO createProducto(ProductoDTO productoDTO) {
        if (productoDTO.getPrecio() < 0) {
            throw new PrecioNegativoException("El precio no puede ser negativo");
        }
        
        Producto producto = new Producto();
        producto.setNombre(productoDTO.getNombre());
        producto.setDescripcion(productoDTO.getDescripcion());
        producto.setPrecio(productoDTO.getPrecio());
        
        // Asignar categorías
        if (productoDTO.getCategoriasIds() != null && !productoDTO.getCategoriasIds().isEmpty()) {
            List<Categoria> categorias = productoDTO.getCategoriasIds().stream()
                    .map(id -> categoriaRepository.findById(id)
                            .orElseThrow(() -> new CategoriaNotFoundException(id)))
                    .collect(Collectors.toList());
            producto.setCategorias(categorias);
        }
        
        Producto savedProducto = productoRepository.save(producto);
        return convertToDTO(savedProducto);
    }

    @Transactional
    public ProductoDTO updateProducto(Long id, ProductoUpdateDTO productoDTO) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        
        if (productoDTO.getPrecio() != null && productoDTO.getPrecio() < 0) {
            throw new PrecioNegativoException("El precio no puede ser negativo");
        }
        
        if (productoDTO.getNombre() != null) {
            producto.setNombre(productoDTO.getNombre());
        }
        if (productoDTO.getDescripcion() != null) {
            producto.setDescripcion(productoDTO.getDescripcion());
        }
        if (productoDTO.getPrecio() != null) {
            producto.setPrecio(productoDTO.getPrecio());
        }
        
        // Actualizar categorías si se proporcionan
        if (productoDTO.getCategoriasIds() != null) {
            List<Categoria> categorias = productoDTO.getCategoriasIds().stream()
                    .map(categoriaId -> categoriaRepository.findById(categoriaId)
                            .orElseThrow(() -> new CategoriaNotFoundException(categoriaId)))
                    .collect(Collectors.toList());
            producto.setCategorias(categorias);
        }
        
        Producto updatedProducto = productoRepository.save(producto);
        return convertToDTO(updatedProducto);
    }

    @Transactional
    public void deleteProducto(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new ProductoNotFoundException(id);
        }
        productoRepository.deleteById(id);
    }
    
    @Transactional
    public ProductoDTO addCategoriaToProducto(Long productoId, Long categoriaId) {
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new ProductoNotFoundException(productoId));
        
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new CategoriaNotFoundException(categoriaId));
        
        if (!producto.getCategorias().contains(categoria)) {
            producto.getCategorias().add(categoria);
            productoRepository.save(producto);
        }
        
        return convertToDTO(producto);
    }
    
    @Transactional
    public ProductoDTO removeCategoriaFromProducto(Long productoId, Long categoriaId) {
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new ProductoNotFoundException(productoId));
        
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new CategoriaNotFoundException(categoriaId));
        
        producto.getCategorias().remove(categoria);
        productoRepository.save(producto);
        
        return convertToDTO(producto);
    }
    
    private ProductoDTO convertToDTO(Producto producto) {
        ProductoDTO dto = new ProductoDTO();
        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setDescripcion(producto.getDescripcion());
        dto.setPrecio(producto.getPrecio());
        
        if (producto.getCategorias() != null) {
            dto.setCategoriasIds(producto.getCategorias().stream()
                    .map(Categoria::getId)
                    .collect(Collectors.toList()));
            dto.setCategoriasNombres(producto.getCategorias().stream()
                    .map(Categoria::getNombre)
                    .collect(Collectors.toList()));
        }
        
        return dto;
    }
}
