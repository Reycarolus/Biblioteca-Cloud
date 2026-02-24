package com.example.biblioteca.dto.put;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Modelo para actualizar los datos de un socio")
public class SocioUpdateDTO {
    @Email(message = "El formato del email no es válido")
    @NotBlank(message = "El email es obligatorio")
    private String email;

    @NotBlank(message = "El estado del carnet es obligatorio")
    private String estadoCarnet;

    @NotBlank(message = "El tipo del carnet es obligatorio")
    private String tipoCarnet;


}