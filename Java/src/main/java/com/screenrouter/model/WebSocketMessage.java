package com.screenrouter.model;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WebSocketMessage {
    private String type; // "config", "switch", "status"
    private Object data;
    private String timestamp;
} 