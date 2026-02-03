package com.example.event.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EventResponse {
    private Long id;
    private String name;
    private String location;
    private String description;
}
