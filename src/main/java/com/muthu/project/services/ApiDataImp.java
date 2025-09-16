package com.muthu.project.services;

import com.muthu.project.modal.dto.ApiDataRequest;
import com.muthu.project.modal.dto.ApiDataResponse;
import com.muthu.project.modal.entity.ApiData;
import com.muthu.project.modal.mapper.ApiDataMapper;
import com.muthu.project.repo.ApiDataRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApiDataImp implements ApiDataSer {
    private final ApiDataRepo apiDataRepository;

    public ApiDataImp(ApiDataRepo apiDataRepository) {
        this.apiDataRepository = apiDataRepository;
    }

    @Override
    public List<ApiDataResponse> displayAllData() {
        return apiDataRepository.findAll()
                .stream()
                .map(ApiDataMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ApiDataResponse displayLastData() {
        ApiData lastData = apiDataRepository.findTopByOrderByDateTimeDesc();
        return ApiDataMapper.toResponse(lastData);
    }


    @Override
    public ApiDataResponse insert(ApiDataRequest apiDataRequest) {
        ApiData entity = ApiDataMapper.toEntity(apiDataRequest);
        ApiData saved = apiDataRepository.save(entity);
        return ApiDataMapper.toResponse(saved);
    }
}
