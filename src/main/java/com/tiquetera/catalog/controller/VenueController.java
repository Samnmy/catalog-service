package com.tiquetera.catalog.controller;

import com.tiquetera.catalog.dto.VenueDTO;
import com.tiquetera.catalog.service.VenueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/venues")
@Tag(name = "Venues", description = "API para gestión de venues")
public class VenueController {

    @Autowired
    private VenueService venueService;

    @GetMapping
    @Operation(summary = "Obtener todos los venues", description = "Retorna una lista de todos los venues disponibles")
    public ResponseEntity<List<VenueDTO>> getAllVenues() {
        List<VenueDTO> venues = venueService.getAllVenues();
        return ResponseEntity.ok(venues);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener venue por ID", description = "Retorna un venue específico basado en su ID")
    public ResponseEntity<VenueDTO> getVenueById(@PathVariable Long id) {
        Optional<VenueDTO> venue = venueService.getVenueById(id);
        return venue.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo venue", description = "Crea un nuevo venue con la información proporcionada")
    public ResponseEntity<?> createVenue(@RequestBody VenueDTO venue) {
        try {
            VenueDTO createdVenue = venueService.createVenue(venue);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdVenue);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar venue existente", description = "Actualiza un venue existente con la información proporcionada")
    public ResponseEntity<?> updateVenue(@PathVariable Long id, @RequestBody VenueDTO venue) {
        try {
            Optional<VenueDTO> updatedVenue = venueService.updateVenue(id, venue);
            return updatedVenue.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar venue", description = "Elimina un venue basado en su ID")
    public ResponseEntity<Void> deleteVenue(@PathVariable Long id) {
        boolean deleted = venueService.deleteVenue(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}