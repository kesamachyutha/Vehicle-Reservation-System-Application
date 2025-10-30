package com.vrs.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vrs.config.TestSecurityConfig;
import org.springframework.context.annotation.Import;
import com.vrs.dto.SearchCriteriaDTO;
import com.vrs.dto.VehicleDTO;
import com.vrs.service.VehicleService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SearchController.class)
@Import(TestSecurityConfig.class)
public class SearchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @SuppressWarnings("removal")
    @MockBean
    private VehicleService vehicleService;

    @Autowired
    private ObjectMapper objectMapper;

//    @Test
//    public void testSearchVehicles() throws Exception {
//        SearchCriteriaDTO criteria = new SearchCriteriaDTO();
//        criteria.setBranchId(1L);
//        criteria.setVehicleType("SUV");
//        criteria.setInsuranceExpiryMonth(8);
//        criteria.setServiceDueMonth(9);
//
//        VehicleDTO vehicle = new VehicleDTO();
//        vehicle.setVehicleNumber("KA01AB1234");
//        vehicle.setVehicleType("SUV");
//        vehicle.setBranchId(1L);
//
//        Mockito.when(vehicleService.searchVehicles(any(SearchCriteriaDTO.class)))
//                .thenReturn(Collections.singletonList(vehicle));
//
//        mockMvc.perform(post("/api/search/vehicles")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(criteria)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$[0].vehicleNumber").value("KA01AB1234"))
//                .andExpect(jsonPath("$[0].vehicleType").value("SUV"));
//    }
}
