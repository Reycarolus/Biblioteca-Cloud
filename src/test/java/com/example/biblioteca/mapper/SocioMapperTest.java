package com.example.biblioteca.mapper;

import com.example.biblioteca.dto.get.SocioDTO;
import com.example.biblioteca.model.Carnet;
import com.example.biblioteca.model.Socio;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SocioMapperTest {

    private final SocioMapper socioMapper = new SocioMapper(); // O @Autowired si es un Componente

    @Test
    void debeMapearEntidadADTO_ConDatosDeCarnet() {
        // 1. Arrange: Creamos una entidad completa con su relación
        Socio socio = new Socio();
        socio.setId(1L);
        socio.setNombre("Harry Potter");
        socio.setEmail("harry@hogwarts.com");

        Carnet carnet = new Carnet();
        carnet.setNumeroCarnet("CRN-2026-001");
        carnet.setTipo("Adulto");

        socio.setCarnet(carnet); // Establecemos la relación 1:1

        // 2. Act: Llamamos al método que quieres testear
        SocioDTO dto = socioMapper.toDTO(socio);

        // 3. Assert: Verificamos que el DTO tiene los datos del Carnet
        assertNotNull(dto);
        assertEquals("Harry Potter", dto.getNombre());
        // Aquí es donde "haces tu trabajo": verificas que el número de carnet
        // de la entidad anidada ha llegado al campo plano del DTO
        assertEquals("CRN-2026-001", dto.getNumeroCarnet());
    }
}