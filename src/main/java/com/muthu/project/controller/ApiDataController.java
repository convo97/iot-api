package com.muthu.project.controller;

import com.muthu.project.modal.dto.ApiDataRequest;
import com.muthu.project.modal.dto.ApiDataResponse;
import com.muthu.project.services.ApiDataSer;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/data")
public class ApiDataController {

    private final ApiDataSer apiDataSer;

    public ApiDataController(ApiDataSer apiDataSer) {
        this.apiDataSer = apiDataSer;
    }

    @GetMapping
    public List<ApiDataResponse> getAllData() {
        return apiDataSer.displayAllData();
    }

    @GetMapping("/last")
    public ApiDataResponse getLastData() {
        return apiDataSer.displayLastData();
    }

    @PostMapping
    public ApiDataResponse insertData(@RequestBody ApiDataRequest apiDataResponse) {
        return apiDataSer.insert(apiDataResponse);
    }
}