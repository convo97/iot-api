package com.muthu.project.modal.mapper;

import com.muthu.project.modal.dto.ApiDataRequest;
import com.muthu.project.modal.dto.ApiDataResponse;
import com.muthu.project.modal.entity.ApiData;

import java.time.LocalDateTime;

public class ApiDataMapper {
    // Request DTO -> Entity
    public static ApiData toEntity(ApiDataRequest request) {
        ApiData entity = new ApiData();
        entity.setInfo(request.getInfo());
        entity.setVoltage(request.getVoltage());
        entity.setCurrent(request.getCurrent());
        entity.setHumidity(request.getHumidity());
        entity.setTemperature(request.getTemperature());
        entity.setMoisture(request.getMoisture());
        entity.setPhValue(request.getPhValue());
        entity.setDateTime(LocalDateTime.now()); // auto-set current timestamp
        return entity;
    }

    // Entity -> Response DTO
    public static ApiDataResponse toResponse(ApiData entity) {
        ApiDataResponse response = new ApiDataResponse();
        response.setId(entity.getId());
        response.setInfo(entity.getInfo());
        response.setVoltage(entity.getVoltage());
        response.setCurrent(entity.getCurrent());
        response.setHumidity(entity.getHumidity());
        response.setTemperature(entity.getTemperature());
        response.setMoisture(entity.getMoisture());
        response.setPhValue(entity.getPhValue());
        response.setDateTime(entity.getDateTime());
        return response;
    }
}

