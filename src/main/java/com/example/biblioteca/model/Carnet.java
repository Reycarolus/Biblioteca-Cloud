package com.example.biblioteca.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "carnets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Carnet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroCarnet;
    private String tipo;
    private String estado;

    @OneToOne(mappedBy = "carnet")
    @JsonIgnore
    private Socio socio;
}