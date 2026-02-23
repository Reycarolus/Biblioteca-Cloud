package com.example.biblioteca.repository;

import com.example.biblioteca.model.Carnet;
import com.example.biblioteca.model.Socio;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

// @DataJpaTest levanta SOLO la capa JPA con una base de datos H2 en memoria
// No necesita Docker ni conexión externa
@DataJpaTest
class SocioRepositoryTest {

    @Autowired
    private SocioRepository socioRepository;

    // TestEntityManager nos permite insertar datos de prueba directamente
    @Autowired
    private TestEntityManager entityManager;

    @Test
    void cuandoGuardarSocio_entoncesSeAsignaId() {
        // GIVEN: Preparamos un socio con su carnet
        Carnet carnet = new Carnet();
        carnet.setNumeroCarnet("TEST-001");
        carnet.setTipo("Adulto");
        carnet.setEstado("Activo");

        Socio socio = new Socio();
        socio.setNombre("Harry Potter");
        socio.setEmail("harry@hogwarts.com");
        socio.setCarnet(carnet);
        carnet.setSocio(socio);

        // WHEN: Guardamos el socio
        Socio guardado = socioRepository.save(socio);

        // THEN: Debe tener ID asignado y los datos correctos
        assertNotNull(guardado.getId());
        assertEquals("Harry Potter", guardado.getNombre());
        assertEquals("TEST-001", guardado.getCarnet().getNumeroCarnet());
    }

    @Test
    void cuandoBuscarPorId_entoncesRetornaSocio() {
        // GIVEN: Insertamos un socio directamente en el contexto JPA
        Socio socio = new Socio();
        socio.setNombre("Hermione");
        socio.setEmail("hermione@hogwarts.com");
        Socio persistido = entityManager.persistAndFlush(socio);

        // WHEN: Buscamos por ID
        Optional<Socio> encontrado = socioRepository.findById(persistido.getId());

        // THEN: Debe existir y tener el nombre correcto
        assertTrue(encontrado.isPresent());
        assertEquals("Hermione", encontrado.get().getNombre());
    }

    @Test
    void cuandoBorrarSocio_entoncesNoExiste() {
        // GIVEN: Creamos y guardamos un socio
        Socio socio = new Socio();
        socio.setNombre("Ron Weasley");
        socio.setEmail("ron@hogwarts.com");
        Socio persistido = entityManager.persistAndFlush(socio);
        Long id = persistido.getId();

        // WHEN: Lo borramos
        socioRepository.deleteById(id);

        // THEN: Ya no debe existir
        assertFalse(socioRepository.existsById(id));
    }
}