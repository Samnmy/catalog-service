package com.tiquetera.catalog.service;

import com.tiquetera.catalog.dto.EventDTO;
import com.tiquetera.catalog.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    public List<EventDTO> getAllEvents() {
        return eventRepository.findAll();
    }

    public Optional<EventDTO> getEventById(Long id) {
        return eventRepository.findById(id);
    }

    public EventDTO createEvent(EventDTO event) {
        // Validación mínima
        if (event.getName() == null || event.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Event name cannot be empty");
        }
        return eventRepository.save(event);
    }

    public Optional<EventDTO> updateEvent(Long id, EventDTO event) {
        if (!eventRepository.existsById(id)) {
            return Optional.empty();
        }
        if (event.getName() == null || event.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Event name cannot be empty");
        }
        event.setId(id);
        return Optional.of(eventRepository.save(event));
    }

    public boolean deleteEvent(Long id) {
        return eventRepository.deleteById(id);
    }
}