package com.api.e_commerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.api.e_commerce.model.Autor;
import com.api.e_commerce.service.AutorService;

@RestController
@RequestMapping("/api/autores")
public class AutorController {
    
    @Autowired
    private AutorService autorService;

    // GET /api/autores - Obtener todos los autores
    @GetMapping
    public List<Autor> getAllAutores() {
        return autorService.getAllAutores();
    }

    // GET /api/autores/{id} - Obtener autor por ID
    @GetMapping("/{id}")
    public Autor getAutorById(@PathVariable Long id) {
        return autorService.getAutorById(id);
    }

    // POST /api/autores - Crear nuevo autor
    @PostMapping
    public Autor createAutor(@RequestBody Autor autor) {
        return autorService.saveAutor(autor);
    }

    // PUT /api/autores/{id} - Actualizar autor
    @PutMapping("/{id}")
    public Autor updateAutor(@PathVariable Long id, @RequestBody Autor autor) {
        return autorService.updateAutor(id, autor);
    }

    // DELETE /api/autores/{id} - Eliminar autor
    @DeleteMapping("/{id}")
    public void deleteAutor(@PathVariable Long id) {
        autorService.deleteAutor(id);
    }
    
    // GET /api/autores/nacionalidad/{nacionalidad} - Buscar por nacionalidad
    @GetMapping("/nacionalidad/{nacionalidad}")
    public List<Autor> getAutoresByNacionalidad(@PathVariable String nacionalidad) {
        return autorService.getAutoresByNacionalidad(nacionalidad);
    }
    
    // GET /api/autores/buscar/{nombre} - Buscar por nombre
    @GetMapping("/buscar/{nombre}")
    public List<Autor> getAutoresByNombre(@PathVariable String nombre) {
        return autorService.getAutoresByNombre(nombre);
    }
}
