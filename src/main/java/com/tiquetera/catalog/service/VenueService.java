package com.tiquetera.catalog.service;

import com.tiquetera.catalog.dto.VenueDTO;
import com.tiquetera.catalog.repository.VenueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VenueService {

    @Autowired
    private VenueRepository venueRepository;

    public List<VenueDTO> getAllVenues() {
        return venueRepository.findAll();
    }

    public Optional<VenueDTO> getVenueById(Long id) {
        return venueRepository.findById(id);
    }

    public VenueDTO createVenue(VenueDTO venue) {
        // Validación mínima
        if (venue.getName() == null || venue.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Venue name cannot be empty");
        }
        return venueRepository.save(venue);
    }

    public Optional<VenueDTO> updateVenue(Long id, VenueDTO venue) {
        if (!venueRepository.existsById(id)) {
            return Optional.empty();
        }
        if (venue.getName() == null || venue.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Venue name cannot be empty");
        }
        venue.setId(id);
        return Optional.of(venueRepository.save(venue));
    }

    public boolean deleteVenue(Long id) {
        return venueRepository.deleteById(id);
    }
}