package com.example.biblioteca.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "prestamos")
@Data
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
    @JsonIgnore
    private Socio socio;
}