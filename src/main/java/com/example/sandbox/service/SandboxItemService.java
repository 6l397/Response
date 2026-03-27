package com.example.sandbox.service;

import com.example.sandbox.model.SandboxItem;
import com.example.sandbox.repository.SandboxItemRepository;
import com.example.sandbox.response.ApiResponse;
import com.example.sandbox.response.BaseMetaData;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SandboxItemService {

    private final SandboxItemRepository repository;

    public SandboxItemService(SandboxItemRepository repository) {
        this.repository = repository;
    }

    public SandboxItem getById(Long id) {
        Optional<SandboxItem> item = repository.findById(id);
        return item.orElse(null);
    }

    public ApiResponse<BaseMetaData, SandboxItem> getByIdAsApiResponse(Long id) {

        SandboxItem item = getById(id);

        BaseMetaData meta = new BaseMetaData();

        ApiResponse<BaseMetaData, SandboxItem> response =
                new ApiResponse<>(meta, item);

        return response;
    }
}