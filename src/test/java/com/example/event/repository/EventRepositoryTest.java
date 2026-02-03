package com.example.event.repository;

import com.example.event.entity.Event;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class EventRepositoryTest {
    @Autowired
    private EventRepository repository;

    @Test
    void saveEvent_shouldPersist() {
        Event event = Event.builder()
                .name("Meetup")
                .location("Hyderabad")
                .description("Boot")
                .build();

        Event saved = repository.save(event);
        assertThat(saved.getId()).isNotNull();
    }
}
