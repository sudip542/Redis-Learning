package com.example.ecomerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecomerce.service.RedisPipelineService;

@RestController
@RequestMapping("/api/redis")
public class RedisPipelineController {

    private final RedisPipelineService pipelineService;

    public RedisPipelineController(RedisPipelineService pipelineService) {
        this.pipelineService = pipelineService;
    }

    @PostMapping("/pipeline")
    public List<Object> executePipeline() {

        return pipelineService.saveProducts();
    }
}