package com.example.event.service;

import com.example.event.dto.EventRequest;
import com.example.event.entity.Event;
import com.example.event.repository.EventRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class EventServiceTest {

    private EventRepository repository;
    private EventService service;

    @BeforeEach
    void setup() {
        repository = Mockito.mock(EventRepository.class);
        service = new EventService(repository);
    }

    @Test
    void createEvent_shouldReturnResponse() {
        EventRequest request = new EventRequest();
        request.setName("Conf");
        request.setLocation("Delhi");

        Event event = Event.builder()
                .id(1L)
                .name("Conf")
                .location("Delhi")
                .build();

        Mockito.when(repository.save(Mockito.any())).thenReturn(event);

        var response = service.createEvent(request);

        assertThat(response.getId()).isEqualTo(1L);
    }
}
