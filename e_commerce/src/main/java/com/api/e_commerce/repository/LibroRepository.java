package com.api.e_commerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.api.e_commerce.model.Libro;
import java.util.List;
import java.util.Optional;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    
    // Buscar libro por ISBN
    Optional<Libro> findByIsbn(String isbn);
    
    // Buscar libros por género
    List<Libro> findByGenero(String genero);
    
    // Buscar libros por título (búsqueda parcial)
    List<Libro> findByTituloContainingIgnoreCase(String titulo);
    
    // Buscar libros por autor
    List<Libro> findByAutorId(Long autorId);
    
    // Buscar libros por rango de precio
    List<Libro> findByPrecioBetween(Double precioMin, Double precioMax);
    
    // Buscar libros por número de páginas
    List<Libro> findByPaginasGreaterThan(Integer paginas);
}
