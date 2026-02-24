package com.example.biblioteca.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "prestamos")
@Getter // Cambiado: Solo Getter y Setter, sin @Data
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tituloLibro;
    private LocalDate fechaPrestamo;
    private Boolean devuelto;

    @ManyToOne
    @JoinColumn(name = "socio_id")
    @JsonBackReference // Indica que esta es la parte "hija" que no debe serializarse para evitar el bucle
    private Socio socio;
}