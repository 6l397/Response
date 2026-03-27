package com.example.sandbox;

import com.example.sandbox.model.SandboxItem;
import com.example.sandbox.response.ApiResponse;
import com.example.sandbox.response.BaseMetaData;
import com.example.sandbox.service.SandboxItemService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SandboxItemServiceTest {

    @Autowired
    private SandboxItemService underTest;

    @Test
    void shouldReturnApiResponseNotNull() {

        ApiResponse<BaseMetaData, SandboxItem> response =
                underTest.getByIdAsApiResponse(1L);

        assertNotNull(response);
    }

    @Test
    void shouldReturnMetaNotNull() {

        ApiResponse<BaseMetaData, SandboxItem> response =
                underTest.getByIdAsApiResponse(1L);

        assertNotNull(response.getMeta());
    }

    @Test
    void shouldReturnSuccessTrue() {

        ApiResponse<BaseMetaData, SandboxItem> response =
                underTest.getByIdAsApiResponse(1L);

        assertTrue(response.getMeta().isSuccess());
    }

    @Test
    void shouldReturnCode200() {

        ApiResponse<BaseMetaData, SandboxItem> response =
                underTest.getByIdAsApiResponse(1L);

        assertEquals(200, response.getMeta().getCode());
    }

    @Test
    void shouldReturnItemInData() {

        ApiResponse<BaseMetaData, SandboxItem> response =
                underTest.getByIdAsApiResponse(1L);

        assertFalse(response.getData().isEmpty());
        assertNotNull(response.getData().get(0));
    }
}