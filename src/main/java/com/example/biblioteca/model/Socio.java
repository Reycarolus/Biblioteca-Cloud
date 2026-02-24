package com.example.biblioteca.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "socios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Socio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String email;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "carnet_id", referencedColumnName = "id")
    private Carnet carnet;

    @OneToMany(mappedBy = "socio", cascade = CascadeType.ALL)
    @JsonManagedReference // Indica que esta es la parte "padre" que sí debe mostrar la lista
    private List<Prestamo> prestamos;
}