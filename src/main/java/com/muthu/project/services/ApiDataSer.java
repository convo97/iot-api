package com.muthu.project.services;

import com.muthu.project.modal.dto.ApiDataRequest;
import com.muthu.project.modal.dto.ApiDataResponse;
import com.muthu.project.modal.entity.ApiData;

import java.util.List;

public interface ApiDataSer {
    List<ApiDataResponse> displayAllData();
    ApiDataResponse displayLastData();
    ApiDataResponse insert(ApiDataRequest apiDataRequest);
}
