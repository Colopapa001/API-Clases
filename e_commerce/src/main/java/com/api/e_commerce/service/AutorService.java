package com.api.e_commerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.e_commerce.model.Autor;
import com.api.e_commerce.repository.AutorRepository;

@Service
@Transactional
public class AutorService {
    
    @Autowired
    private AutorRepository autorRepository;

    public List<Autor> getAllAutores() {
        return autorRepository.findAll();
    }

    public Autor getAutorById(Long id) {
        return autorRepository.findById(id).orElse(null);
    }

    public Autor saveAutor(Autor autor) {
        return autorRepository.save(autor);
    }

    public void deleteAutor(Long id) {
        autorRepository.deleteById(id);
    }
    
    public Autor updateAutor(Long id, Autor autorActualizado) {
        return autorRepository.findById(id)
            .map(autor -> {
                autor.setNombre(autorActualizado.getNombre());
                autor.setApellido(autorActualizado.getApellido());
                autor.setEmail(autorActualizado.getEmail());
                autor.setNacionalidad(autorActualizado.getNacionalidad());
                return autorRepository.save(autor);
            })
            .orElse(null);
    }
    
    public List<Autor> getAutoresByNacionalidad(String nacionalidad) {
        return autorRepository.findByNacionalidad(nacionalidad);
    }
    
    public List<Autor> getAutoresByNombre(String nombre) {
        return autorRepository.findByNombreContainingIgnoreCase(nombre);
    }
}
