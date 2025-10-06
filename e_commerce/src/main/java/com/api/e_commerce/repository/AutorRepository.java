package com.api.e_commerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.api.e_commerce.model.Autor;
import java.util.Optional;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
    
    // Buscar autor por email
    Optional<Autor> findByEmail(String email);
    
    // Buscar autores por nacionalidad
    java.util.List<Autor> findByNacionalidad(String nacionalidad);
    
    // Buscar autores por nombre
    java.util.List<Autor> findByNombreContainingIgnoreCase(String nombre);
}
