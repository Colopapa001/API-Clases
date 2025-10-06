package com.api.e_commerce.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonBackReference;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "libros")
public class Libro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String titulo;
    
    @Column(nullable = false)
    private String isbn;
    
    private String genero;
    
    @Column(nullable = false)
    private Integer paginas;
    
    private LocalDate fechaPublicacion;
    
    @Column(nullable = false)
    private Double precio;
    
    // Relación ManyToOne: Muchos libros pertenecen a un autor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id", nullable = false)
    @JsonBackReference // Lado "hijo" de la relación - NO se serializa
    private Autor autor;
}
