package com.example.biblioteca.dto.get;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SocioDTO {
    private Long id;
    private String nombre;
    private String email;
    private String numeroCarnet;
    private List<String> librosPrestados;
}