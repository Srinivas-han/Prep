package com.example.event.controller;

import com.example.event.dto.EventRequest;
import com.example.event.dto.EventResponse;
import com.example.event.service.EventService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EventController.class)
class EventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EventService service;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void createEvent_shouldReturnOk() throws Exception {

        EventRequest request = new EventRequest();
        request.setName("Hackathon");
        request.setLocation("Bangalore");
        request.setDescription("Coding Event");

        EventResponse response = EventResponse.builder()
                .id(1L)
                .name("Hackathon")
                .location("Bangalore")
                .description("Coding Event")
                .build();

        Mockito.when(service.createEvent(Mockito.any()))
                .thenReturn(response);

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Hackathon"));
    }

    @Test
    void getEvent_shouldReturnOk() throws Exception {

        EventResponse response = EventResponse.builder()
                .id(1L)
                .name("Hackathon")
                .location("Bangalore")
                .description("Coding Event")
                .build();

        Mockito.when(service.getEvent(1L)).thenReturn(response);

        mockMvc.perform(get("/api/events/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Hackathon"));
    }
}
