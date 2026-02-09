package com.carolain.inventory.controller;

import com.carolain.inventory.controller.dto.SaleRequest;
import com.carolain.inventory.service.InventoryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(InventoryController.class) // Solo carga la capa Web
class InventoryControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper; // Para convertir objetos a JSON
    @MockBean private InventoryService inventoryService;

    @Test
    void shouldReturnBadRequest_whenStockInsufficient() throws Exception {
        // GIVEN: El servicio lanzará error
        doThrow(new IllegalArgumentException("Not enough stock"))
                .when(inventoryService).processSale(1L, 10);

        SaleRequest request = new SaleRequest(1L, 10);

        // WHEN & THEN:
        mockMvc.perform(post("/api/inventory/sale")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Not enough stock"));
    }
}