package com.zovko.householdplanner.planner_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zovko.householdplanner.planner_api.dtos.ApiResponse;

@RestController
@RequestMapping("/api")
public class HealthcheckController {

    @GetMapping("/healthcheck")
    public ApiResponse<String> healthcheck() {
        return ApiResponse.success("Healthcheck successful", "OK");
    }
}
