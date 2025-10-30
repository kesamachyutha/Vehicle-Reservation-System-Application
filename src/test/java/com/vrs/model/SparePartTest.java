package com.vrs.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SparePartTest {

    // ✅ Positive Test Cases

    @Test
    void testValidSparePartInitialization() {
        SparePart sparePart = new SparePart();
        sparePart.setId(1L);
        sparePart.setName("Brake Pad");
        sparePart.setQuantity(50);
        sparePart.setMinimumThreshold(10);

        Branch branch = new Branch();
        branch.setId(101L);
        branch.setName("Main Branch");
        sparePart.setBranch(branch);

        assertEquals(1L, sparePart.getId());
        assertEquals("Brake Pad", sparePart.getName());
        assertEquals(50, sparePart.getQuantity());
        assertEquals(10, sparePart.getMinimumThreshold());
        assertEquals("Main Branch", sparePart.getBranch().getName());
    }

    // ❌ Negative Test Cases

    @Test
    void testNullName() {
        SparePart sparePart = new SparePart();
        sparePart.setName(null);
        assertNull(sparePart.getName());
    }

    @Test
    void testEmptyName() {
        SparePart sparePart = new SparePart();
        sparePart.setName("");
        assertEquals("", sparePart.getName());
    }

    @Test
    void testNegativeQuantity() {
        SparePart sparePart = new SparePart();
        sparePart.setQuantity(-5);
        assertTrue(sparePart.getQuantity() < 0);
    }

    @Test
    void testNegativeMinimumThreshold() {
        SparePart sparePart = new SparePart();
        sparePart.setMinimumThreshold(-1);
        assertTrue(sparePart.getMinimumThreshold() < 0);
    }

    @Test
    void testNullBranchAssignment() {
        SparePart sparePart = new SparePart();
        sparePart.setBranch(null);
        assertNull(sparePart.getBranch());
    }
}
