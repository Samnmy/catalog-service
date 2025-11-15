package com.tiquetera.catalog.repository;

import com.tiquetera.catalog.dto.EventDTO;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class EventRepository {
    private final List<EventDTO> events = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<EventDTO> findAll() {
        return new ArrayList<>(events);
    }

    public Optional<EventDTO> findById(Long id) {
        return events.stream()
                .filter(event -> event.getId().equals(id))
                .findFirst();
    }

    public EventDTO save(EventDTO event) {
        if (event.getId() == null) {
            event.setId(idCounter.getAndIncrement());
            events.add(event);
        } else {
            events.removeIf(e -> e.getId().equals(event.getId()));
            events.add(event);
        }
        return event;
    }

    public boolean deleteById(Long id) {
        return events.removeIf(event -> event.getId().equals(id));
    }

    public boolean existsById(Long id) {
        return events.stream().anyMatch(event -> event.getId().equals(id));
    }
}