package com.muthu.project.modal.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApiDataResponse {
    private Long id;
    private String info;
    private double voltage;
    private double current;
    private double humidity;
    private double temperature;
    private double moisture;
    private double phValue;
    private LocalDateTime dateTime;
}
