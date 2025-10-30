package com.vrs.controller;

import com.vrs.dto.VehicleDTO;
import com.vrs.service.VehicleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;

public class VehicleControllerTest {

    private MockMvc mockMvc;

    @Mock
    private VehicleService vehicleService;

    @InjectMocks
    private VehicleController vehicleController;

    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(vehicleController).build();
        objectMapper = new ObjectMapper();
    }

    // ✅ Positive Test: Create Vehicle
    @Test
    public void testCreateVehicle() throws Exception {
        VehicleDTO vehicleDTO = new VehicleDTO();
        vehicleDTO.setVehicleNumber("AP16AB1234");

        when(vehicleService.createOrUpdateVehicle(any(VehicleDTO.class))).thenReturn("Vehicle created");

        mockMvc.perform(post("/api/vehicles/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(vehicleDTO)))
                .andExpect(status().isOk())
                .andExpect(content().string("Vehicle created"));
    }

    // ✅ Positive Test: Update Vehicle
//    @Test
//    public void testUpdateVehicle() throws Exception {
//        VehicleDTO vehicleDTO = new VehicleDTO();
//        vehicleDTO.setVehicleNumber("AP16AB1234");
//
//        when(vehicleService.createOrUpdateVehicle(any(VehicleDTO.class))).thenReturn("Vehicle updated");
//
//        mockMvc.perform(put("/api/vehicles/update")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(vehicleDTO)))
//                .andExpect(status().isOk())
//                .andExpect(content().string("Vehicle updated"));
//    }

    // ✅ Positive Test: Get Vehicle
    @Test
    public void testGetVehicle() throws Exception {
        VehicleDTO vehicleDTO = new VehicleDTO();
        vehicleDTO.setVehicleNumber("AP16AB1234");

        when(vehicleService.getVehicleByNumber("AP16AB1234")).thenReturn(vehicleDTO);

        mockMvc.perform(get("/api/vehicles/AP16AB1234")
                        .param("vehicle_number", "AP16AB1234"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.vehicleNumber").value("AP16AB1234"));
    }

    // ❌ Negative Test: Create Vehicle with Invalid Data
    @Test
    public void testCreateVehicleWithInvalidData() throws Exception {
        VehicleDTO vehicleDTO = new VehicleDTO(); // Missing required fields

        when(vehicleService.createOrUpdateVehicle(any(VehicleDTO.class))).thenReturn("Invalid data");

        mockMvc.perform(post("/api/vehicles/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(vehicleDTO)))
                .andExpect(status().isOk()) // Controller doesn't validate, service handles it
                .andExpect(content().string("Invalid data"));
    }

    // ❌ Negative Test: Get Vehicle with Missing Param
    @Test
    public void testGetVehicleMissingParam() throws Exception {
        mockMvc.perform(get("/api/vehicles/AP16AB1234"))
                .andExpect(status().isBadRequest()); // Missing required request param
    }
}
