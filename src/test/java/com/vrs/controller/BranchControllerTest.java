package com.vrs.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vrs.dto.BranchDTO;
import com.vrs.model.Branch;
import com.vrs.repository.BranchRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class BranchControllerTest {

    private MockMvc mockMvc;

    @Mock
    private BranchRepository branchRepository;

    @InjectMocks
    private BranchController branchController;

    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(branchController).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    public void testCreateBranch() throws Exception {
        BranchDTO dto = new BranchDTO();
        dto.setName("Main Branch");
        dto.setLocation("Vijayawada");

        Branch branch = new Branch();
        branch.setName(dto.getName());
        branch.setLocation(dto.getLocation());

        when(branchRepository.save(any(Branch.class))).thenReturn(branch);

        mockMvc.perform(post("/api/branches")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Main Branch"))
                .andExpect(jsonPath("$.location").value("Vijayawada"));
    }

    // ✅ Positive Test: Update Branch
    @Test
    public void testUpdateBranch() throws Exception {
        BranchDTO dto = new BranchDTO();
        dto.setName("Updated Branch");
        dto.setLocation("Guntur");

        Branch existingBranch = new Branch();
        existingBranch.setId(1L);
        existingBranch.setName("Old Branch");
        existingBranch.setLocation("Vijayawada");

        when(branchRepository.findById(1L)).thenReturn(Optional.of(existingBranch));
        when(branchRepository.save(any(Branch.class))).thenReturn(existingBranch);

        mockMvc.perform(put("/api/branches/1")
                        .param("Branch ID", "1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Branch"))
                .andExpect(jsonPath("$.location").value("Guntur"));
    }

    // ✅ Positive Test: Get All Branches
    @Test
    public void testGetAllBranches() throws Exception {
        Branch branch1 = new Branch();
        branch1.setName("Branch A");
        branch1.setLocation("City A");

        Branch branch2 = new Branch();
        branch2.setName("Branch B");
        branch2.setLocation("City B");

        List<Branch> branches = Arrays.asList(branch1, branch2);

        when(branchRepository.findAll()).thenReturn(branches);

        mockMvc.perform(get("/api/branches"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }

    // ✅ Positive Test: Get Branch by ID
    @Test
    public void testGetBranchById() throws Exception {
        Branch branch = new Branch();
        branch.setId(1L);
        branch.setName("Branch A");
        branch.setLocation("City A");

        when(branchRepository.findById(1L)).thenReturn(Optional.of(branch));

        mockMvc.perform(get("/api/branches/1")
                        .param("Branch ID", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Branch A"));
    }

    // ✅ Positive Test: Delete Branch
//    @Test
//    public void testDeleteBranch() throws Exception {
//        when(branchRepository.existsById(1L)).thenReturn(true);
//        doNothing().when(branchRepository).deleteById(1L);
//
//        mockMvc.perform(delete("/api/branches/1")
//                        .param("Branch ID", "1"))
//                .andExpect(status().isNoContent());
//    }

    // ❌ Negative Test: Update Non-Existent Branch
    @Test
    public void testUpdateNonExistentBranch() throws Exception {
        BranchDTO dto = new BranchDTO();
        dto.setName("Ghost Branch");
        dto.setLocation("Nowhere");

        when(branchRepository.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(put("/api/branches/99")
                        .param("Branch ID", "99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isNotFound());
    }

    // ❌ Negative Test: Get Branch by Invalid ID
    @Test
    public void testGetBranchByInvalidId() throws Exception {
        when(branchRepository.findById(999L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/branches/999")
                        .param("Branch ID", "999"))
                .andExpect(status().isNotFound());
    }

    // ❌ Negative Test: Delete Non-Existent Branch
    @Test
    public void testDeleteNonExistentBranch() throws Exception {
        when(branchRepository.existsById(999L)).thenReturn(false);

        mockMvc.perform(delete("/api/branches/999")
                        .param("Branch ID", "999"))
                .andExpect(status().isNotFound());
    }
}
