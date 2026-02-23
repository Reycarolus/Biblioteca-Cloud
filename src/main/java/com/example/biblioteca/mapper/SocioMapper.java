package com.example.biblioteca.mapper;

import com.example.biblioteca.dto.post.SocioCreateDTO;
import com.example.biblioteca.dto.get.SocioDTO;
import com.example.biblioteca.dto.put.SocioUpdateDTO;
import com.example.biblioteca.model.Carnet;
import com.example.biblioteca.model.Prestamo;
import com.example.biblioteca.model.Socio;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class SocioMapper {

    // GET: De Entidad a DTO
    public SocioDTO toDTO(Socio socio) {
        if (socio == null) return null;

        SocioDTO dto = new SocioDTO();
        dto.setId(socio.getId());
        dto.setNombre(socio.getNombre());
        dto.setEmail(socio.getEmail());

        // Mapeo de la relación 1:1 (Carnet)
        if (socio.getCarnet() != null) {
            dto.setNumeroCarnet(socio.getCarnet().getNumeroCarnet());
        } else {
            dto.setNumeroCarnet("SIN CARNET");
        }

        // Mapeo de la relación 1:N (Préstamos)
        // Convertimos la lista de objetos Prestamo a una lista de Strings (títulos)
        if (socio.getPrestamos() != null) {
            List<String> titulos = socio.getPrestamos().stream()
                    .map(Prestamo::getTituloLibro)
                    .collect(Collectors.toList());
            dto.setLibrosPrestados(titulos);
        } else {
            dto.setLibrosPrestados(new ArrayList<>());
        }

        return dto;
    }

    // POST: De DTO a Entidad
    public Socio toEntity(SocioCreateDTO dto) {
        if (dto == null) return null;

        Socio socio = new Socio();
        socio.setNombre(dto.getNombre());
        socio.setEmail(dto.getEmail());

        // Creamos el carnet asociado (1:1)
        Carnet carnet = new Carnet();
        carnet.setNumeroCarnet(dto.getNumeroCarnet());
        carnet.setTipo(dto.getTipoCarnet());
        carnet.setEstado("Activo");

        // Establecemos la relación bidireccional
        socio.setCarnet(carnet);
        carnet.setSocio(socio);

        return socio;
    }

    public void updateSocioFromDTO(SocioUpdateDTO dto, Socio socio) {
        if (dto == null || socio == null) return;

        socio.setEmail(dto.getEmail());

        if (socio.getCarnet() != null) {
            socio.getCarnet().setEstado(dto.getEstadoCarnet());
        }
    }
}