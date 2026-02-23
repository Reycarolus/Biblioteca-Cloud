package com.example.biblioteca.service;

import com.example.biblioteca.dto.get.SocioDTO;
import com.example.biblioteca.dto.post.SocioCreateDTO;
import com.example.biblioteca.mapper.SocioMapper;
import com.example.biblioteca.model.Socio;
import com.example.biblioteca.repository.SocioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SocioServiceTest {

    @Mock
    private SocioRepository socioRepository;

    @Mock
    private SocioMapper socioMapper;

    @InjectMocks
    private SocioService socioService;

    private SocioCreateDTO createDTO;
    private Socio socioEntidad;
    private SocioDTO socioDTO;

    @BeforeEach
    void setUp() {
        // Datos de prueba
        createDTO = new SocioCreateDTO("Carlos", "carlos@email.com", "BCN-001", "Adulto");
        socioEntidad = new Socio();
        socioEntidad.setNombre("Carlos");
        socioDTO = new SocioDTO();
        socioDTO.setNombre("Carlos");
    }

    @Test
    void cuandoCrearSocio_entoncesRetornaSocioDTO() {
        // GIVEN: Configuramos los mocks
        when(socioMapper.toEntity(any(SocioCreateDTO.class))).thenReturn(socioEntidad);
        when(socioRepository.save(any(Socio.class))).thenReturn(socioEntidad);
        when(socioMapper.toDTO(any(Socio.class))).thenReturn(socioDTO);

        // WHEN: Ejecutamos el método del servicio
        SocioDTO resultado = socioService.crearSocio(createDTO);

        // THEN: Verificamos que todo sea correcto
        assertNotNull(resultado);
        assertEquals("Carlos", resultado.getNombre());
        verify(socioRepository, times(1)).save(any(Socio.class));
    }


}