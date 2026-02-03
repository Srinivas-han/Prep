package com.example.event.service;

import com.example.event.dto.EventRequest;
import com.example.event.dto.EventResponse;
import com.example.event.entity.Event;
import com.example.event.exception.EventNotFoundException;
import com.example.event.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository repository;

    public EventResponse createEvent(EventRequest request) {
        Event event = Event.builder()
                .name(request.getName())
                .location(request.getLocation())
                .description(request.getDescription())
                .build();

        Event saved = repository.save(event);

        return EventResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .location(saved.getLocation())
                .description(saved.getDescription())
                .build();
    }

    public EventResponse getEvent(Long id) {
        Event event = repository.findById(id)
                .orElseThrow(() -> new EventNotFoundException("Event not found with ID: " + id));

        return EventResponse.builder()
                .id(event.getId())
                .name(event.getName())
                .location(event.getLocation())
                .description(event.getDescription())
                .build();
    }
}
