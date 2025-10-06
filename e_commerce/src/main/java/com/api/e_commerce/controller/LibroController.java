package com.api.e_commerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.api.e_commerce.model.Libro;
import com.api.e_commerce.service.LibroService;

@RestController
@RequestMapping("/api/libros")
public class LibroController {
    
    @Autowired
    private LibroService libroService;

    // GET /api/libros - Obtener todos los libros
    @GetMapping
    public List<Libro> getAllLibros() {
        return libroService.getAllLibros();
    }

    // GET /api/libros/{id} - Obtener libro por ID
    @GetMapping("/{id}")
    public Libro getLibroById(@PathVariable Long id) {
        return libroService.getLibroById(id);
    }

    // POST /api/libros - Crear nuevo libro
    @PostMapping
    public Libro createLibro(@RequestBody Libro libro) {
        return libroService.saveLibro(libro);
    }

    // PUT /api/libros/{id} - Actualizar libro
    @PutMapping("/{id}")
    public Libro updateLibro(@PathVariable Long id, @RequestBody Libro libro) {
        return libroService.updateLibro(id, libro);
    }

    // DELETE /api/libros/{id} - Eliminar libro
    @DeleteMapping("/{id}")
    public void deleteLibro(@PathVariable Long id) {
        libroService.deleteLibro(id);
    }
    
    // GET /api/libros/genero/{genero} - Buscar libros por género
    @GetMapping("/genero/{genero}")
    public List<Libro> getLibrosByGenero(@PathVariable String genero) {
        return libroService.getLibrosByGenero(genero);
    }
    
    // GET /api/libros/buscar/{titulo} - Buscar libros por título
    @GetMapping("/buscar/{titulo}")
    public List<Libro> getLibrosByTitulo(@PathVariable String titulo) {
        return libroService.getLibrosByTitulo(titulo);
    }
    
    // GET /api/libros/autor/{autorId} - Buscar libros por autor
    @GetMapping("/autor/{autorId}")
    public List<Libro> getLibrosByAutor(@PathVariable Long autorId) {
        return libroService.getLibrosByAutor(autorId);
    }
    
    // GET /api/libros/precio/{precioMin}/{precioMax} - Buscar libros por rango de precio
    @GetMapping("/precio/{precioMin}/{precioMax}")
    public List<Libro> getLibrosByPrecioRange(
            @PathVariable Double precioMin, 
            @PathVariable Double precioMax) {
        return libroService.getLibrosByPrecioRange(precioMin, precioMax);
    }
    
    // GET /api/libros/paginas/{paginas} - Buscar libros con más de X páginas
    @GetMapping("/paginas/{paginas}")
    public List<Libro> getLibrosByPaginas(@PathVariable Integer paginas) {
        return libroService.getLibrosByPaginas(paginas);
    }
    
    // POST /api/libros/autor/{autorId} - Crear libro para un autor específico
    @PostMapping("/autor/{autorId}")
    public Libro createLibroWithAutor(@PathVariable Long autorId, @RequestBody Libro libro) {
        return libroService.createLibroWithAutor(autorId, libro);
    }
}
