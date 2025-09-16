package com.muthu.project.modal.dto;

import lombok.Data;

@Data
public class ApiDataRequest {
    private String info;
    private double voltage;
    private double current;
    private double humidity;
    private double temperature;
    private double moisture;
    private double phValue;
}
