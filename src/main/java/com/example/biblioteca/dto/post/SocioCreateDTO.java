package com.example.biblioteca.dto.post;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SocioCreateDTO {
    @Schema(description = "Nombre completo del socio", example = "Harry Potter")
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Schema(description = "Correo institucional único", example = "harry.potter@hogwarts.com")
    @Email(message = "El formato del email no es válido")
    @NotBlank(message = "El email es obligatorio")
    private String email;

    @NotBlank(message = "Debe asignarse un número de carnet inicial")
    private String numeroCarnet;
    @Pattern(
            regexp = "^(Infantil|Adulto)$",
            message = "El tipo de carnet debe ser 'Infantil' o 'Adulto'"
    )
    private String tipoCarnet; // "Infantil" o "Adulto"
}