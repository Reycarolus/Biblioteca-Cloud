package com.example.biblioteca.service;

import com.example.biblioteca.dto.post.SocioCreateDTO;
import com.example.biblioteca.dto.get.SocioDTO;
import com.example.biblioteca.dto.put.SocioUpdateDTO;
import com.example.biblioteca.mapper.SocioMapper;
import com.example.biblioteca.model.Socio;
import com.example.biblioteca.repository.SocioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SocioService {

    @Autowired
    private SocioRepository socioRepository;

    @Autowired
    private SocioMapper socioMapper;

    // Obtener todos los socios (GET)
    public List<SocioDTO> getAllSocios() {
        return socioRepository.findAll().stream()
                .map(socioMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Obtener socio por ID (GET)
    public SocioDTO getSocioById(Long id) {
        return socioMapper.toDTO(
                socioRepository.findById(id).orElseThrow(() ->
                        new java.util.NoSuchElementException("Socio no encontrado"))
        );
    }

    // Crear Socio con su Carnet (POST)
    public SocioDTO crearSocio(SocioCreateDTO createDTO) {
        // Convertimos el DTO a Entidad usando el mapper manual
        Socio socio = socioMapper.toEntity(createDTO);

        // Al igual que con el Estudiante y su Mascota,
        // aseguramos la relación bidireccional antes de guardar
        if (socio.getCarnet() != null) {
            socio.getCarnet().setSocio(socio);
        }

        // Guardamos en la base de datos de AWS
        Socio guardado = socioRepository.save(socio);

        // Devolvemos el DTO resultante
        return socioMapper.toDTO(guardado);
    }

    // Borrar socio (DELETE)
    public void borrarSocio(Long id) {
        // Verificamos si existe antes de borrar (buena práctica para la rúbrica)
        if (!socioRepository.existsById(id)) {
            throw new RuntimeException("El socio con id " + id + " no existe.");
        }

        // Al borrar el socio, por el CascadeType.ALL que pusimos en la Entidad,
        // se borrará automáticamente su carnet y sus préstamos.
        socioRepository.deleteById(id);
    }

    //Actualizar socio (PUT)
    public SocioDTO actualizarSocio(Long id, SocioUpdateDTO updateDTO) {
        // Buscamos el socio existente en AWS
        Socio socioExistente = socioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Socio no encontrado"));

        // Actualizamos la entidad usando el mapper manual
        socioMapper.updateSocioFromDTO(updateDTO, socioExistente);

        // Guardamos los cambios
        Socio actualizado = socioRepository.save(socioExistente);

        // Devolvemos el DTO
        return socioMapper.toDTO(actualizado);
    }
}