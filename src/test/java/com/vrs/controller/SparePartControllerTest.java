package com.vrs.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vrs.model.SparePart;
import com.vrs.service.SparePartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class SparePartControllerTest {

    private MockMvc mockMvc;

    @Mock
    private SparePartService sparePartService;

    @InjectMocks
    private SparePartController sparePartController;

    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(sparePartController).build();
        objectMapper = new ObjectMapper();
    }

    // ✅ Positive Test: Add Spare Part
    @Test
    public void testAddSparePart() throws Exception {
        SparePart part = new SparePart();
        part.setName("Brake Pad");

        when(sparePartService.addOrUpdateSparePart(any(SparePart.class))).thenReturn("Spare part added");

        mockMvc.perform(post("/api/spare-parts/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(part)))
                .andExpect(status().isOk())
                .andExpect(content().string("Spare part added"));
    }

    // ❌ Negative Test: Add Spare Part with Missing Fields
    @Test
    public void testAddSparePartWithMissingFields() throws Exception {
        SparePart part = new SparePart(); // Missing name and stock

        when(sparePartService.addOrUpdateSparePart(any(SparePart.class))).thenReturn("Invalid input");

        mockMvc.perform(post("/api/spare-parts/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(part)))
                .andExpect(status().isOk())
                .andExpect(content().string("Invalid input"));
    }

    // ❌ Negative Test: Get Low Stock Parts When None Exist
    @Test
    public void testGetLowStockPartsWhenEmpty() throws Exception {
        when(sparePartService.getLowStockParts()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/spare-parts/low-stock"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }
}
