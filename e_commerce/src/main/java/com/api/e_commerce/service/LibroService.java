package com.api.e_commerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.e_commerce.model.Libro;
import com.api.e_commerce.model.Autor;
import com.api.e_commerce.repository.LibroRepository;
import com.api.e_commerce.repository.AutorRepository;

@Service
@Transactional
public class LibroService {
    
    @Autowired
    private LibroRepository libroRepository;
    
    @Autowired
    private AutorRepository autorRepository;

    public List<Libro> getAllLibros() {
        return libroRepository.findAll();
    }

    public Libro getLibroById(Long id) {
        return libroRepository.findById(id).orElse(null);
    }

    public Libro saveLibro(Libro libro) {
        return libroRepository.save(libro);
    }

    public void deleteLibro(Long id) {
        libroRepository.deleteById(id);
    }
    
    public Libro updateLibro(Long id, Libro libroActualizado) {
        return libroRepository.findById(id)
            .map(libro -> {
                libro.setTitulo(libroActualizado.getTitulo());
                libro.setIsbn(libroActualizado.getIsbn());
                libro.setGenero(libroActualizado.getGenero());
                libro.setPaginas(libroActualizado.getPaginas());
                libro.setFechaPublicacion(libroActualizado.getFechaPublicacion());
                libro.setPrecio(libroActualizado.getPrecio());
                libro.setAutor(libroActualizado.getAutor());
                return libroRepository.save(libro);
            })
            .orElse(null);
    }
    
    // Métodos de búsqueda
    public List<Libro> getLibrosByGenero(String genero) {
        return libroRepository.findByGenero(genero);
    }
    
    public List<Libro> getLibrosByTitulo(String titulo) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo);
    }
    
    public List<Libro> getLibrosByAutor(Long autorId) {
        return libroRepository.findByAutorId(autorId);
    }
    
    public List<Libro> getLibrosByPrecioRange(Double precioMin, Double precioMax) {
        return libroRepository.findByPrecioBetween(precioMin, precioMax);
    }
    
    public List<Libro> getLibrosByPaginas(Integer paginas) {
        return libroRepository.findByPaginasGreaterThan(paginas);
    }
    
    // Método para crear libro con autor existente
    public Libro createLibroWithAutor(Long autorId, Libro libro) {
        Autor autor = autorRepository.findById(autorId).orElse(null);
        if (autor != null) {
            libro.setAutor(autor);
            return libroRepository.save(libro);
        }
        return null;
    }
}
