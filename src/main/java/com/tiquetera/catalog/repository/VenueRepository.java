package com.tiquetera.catalog.repository;

import com.tiquetera.catalog.dto.VenueDTO;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class VenueRepository {
    private final List<VenueDTO> venues = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<VenueDTO> findAll() {
        return new ArrayList<>(venues);
    }

    public Optional<VenueDTO> findById(Long id) {
        return venues.stream()
                .filter(venue -> venue.getId().equals(id))
                .findFirst();
    }

    public VenueDTO save(VenueDTO venue) {
        if (venue.getId() == null) {
            venue.setId(idCounter.getAndIncrement());
            venues.add(venue);
        } else {
            venues.removeIf(v -> v.getId().equals(venue.getId()));
            venues.add(venue);
        }
        return venue;
    }

    public boolean deleteById(Long id) {
        return venues.removeIf(venue -> venue.getId().equals(id));
    }

    public boolean existsById(Long id) {
        return venues.stream().anyMatch(venue -> venue.getId().equals(id));
    }
}