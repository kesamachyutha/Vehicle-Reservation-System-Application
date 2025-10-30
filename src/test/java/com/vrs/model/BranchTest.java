package com.vrs.model;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class BranchTest {

    // ✅ Positive Test Cases

    @Test
    void testValidBranchInitialization() {
        Branch branch = new Branch();
        branch.setId(1L);
        branch.setName("Main Branch");
        branch.setLocation("Vijayawada");

        assertEquals(1L, branch.getId());
        assertEquals("Main Branch", branch.getName());
        assertEquals("Vijayawada", branch.getLocation());
    }

    @Test
    void testUserListAssignment() {
        Branch branch = new Branch();
        User user1 = new User();
        User user2 = new User();
        branch.setUsers(Arrays.asList(user1, user2));

        assertNotNull(branch.getUsers());
        assertEquals(2, branch.getUsers().size());
    }

    @Test
    void testVehicleListAssignment() {
        Branch branch = new Branch();
        Vehicle vehicle1 = new Vehicle();
        Vehicle vehicle2 = new Vehicle();
        branch.setVehicles(Arrays.asList(vehicle1, vehicle2));

        assertNotNull(branch.getVehicles());
        assertEquals(2, branch.getVehicles().size());
    }

    // ❌ Negative Test Cases

    @Test
    void testNullName() {
        Branch branch = new Branch();
        branch.setName(null);
        assertNull(branch.getName());
    }

    @Test
    void testEmptyLocation() {
        Branch branch = new Branch();
        branch.setLocation("");
        assertEquals("", branch.getLocation());
    }

    @Test
    void testNullUserList() {
        Branch branch = new Branch();
        branch.setUsers(null);
        assertNull(branch.getUsers());
    }

    @Test
    void testEmptyVehicleList() {
        Branch branch = new Branch();
        branch.setVehicles(Collections.emptyList());
        assertTrue(branch.getVehicles().isEmpty());
    }
}
