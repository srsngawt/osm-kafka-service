package com.springboot.osm.Kafka.Event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OsmEvent {
    private String entity; // USER / PRODUCT / ORDER
    private String action; // CREATED / UPDATED / DELETED
    private Long entityId;
}
