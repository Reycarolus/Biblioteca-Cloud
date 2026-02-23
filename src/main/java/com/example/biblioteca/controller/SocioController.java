package com.example.biblioteca.controller;

import com.example.biblioteca.dto.post.SocioCreateDTO;
import com.example.biblioteca.dto.get.SocioDTO;
import com.example.biblioteca.dto.put.SocioUpdateDTO;
import com.example.biblioteca.service.SocioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/socios")
@Tag(name = "Socio", description = "Gestión de los socios de la biblioteca y sus carnets")
public class SocioController {

    @Autowired
    private SocioService socioService;

    // GET: Obtener todos los socios
    @Operation(summary = "Obtener todos los socios", description = "Devuelve una lista con todos los socios registrados en la base de datos de AWS")
    @GetMapping
    public ResponseEntity<List<SocioDTO>> getAll() {
        List<SocioDTO> socios = socioService.getAllSocios();
        return ResponseEntity.ok(socios);
    }

    // GET: Obtener socio por ID
    @Operation(summary = "Obtener socio por ID")
    @GetMapping("/{id}")
    public ResponseEntity<SocioDTO> getById(@PathVariable Long id) {
        try {
            SocioDTO socio = socioService.getSocioById(id);
            return ResponseEntity.ok(socio);
        } catch (java.util.NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // POST: Crear un nuevo socio
    @Operation(summary = "Crear un nuevo socio", description = "Registra un socio y crea automáticamente su carnet asociado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Socio creado con éxito"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    @PostMapping
    public ResponseEntity<SocioDTO> create(@Valid @RequestBody SocioCreateDTO createDTO) {
        SocioDTO nuevoSocio = socioService.crearSocio(createDTO);
        return new ResponseEntity<>(nuevoSocio, HttpStatus.CREATED);
    }

    // DELETE: Borrar un socio por ID
    @Operation(summary = "Borrar un socio", description = "Elimina al socio y su carnet de la base de datos de AWS RDS")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Socio eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Socio no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        socioService.borrarSocio(id);
        return ResponseEntity.noContent().build();
    }

    // PUT: Actualizar un socio
    @Operation(summary = "Actualizar un socio", description = "Modifica los datos de un socio existente identificado por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Socio actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "El socio con el ID proporcionado no existe"),
            @ApiResponse(responseCode = "400", description = "Datos de actualización inválidos")
    })
    @PutMapping("/{id}")
    public ResponseEntity<SocioDTO> update(@PathVariable Long id, @Valid @RequestBody SocioUpdateDTO updateDTO) {
        SocioDTO actualizado = socioService.actualizarSocio(id, updateDTO);
        return ResponseEntity.ok(actualizado);
    }
}