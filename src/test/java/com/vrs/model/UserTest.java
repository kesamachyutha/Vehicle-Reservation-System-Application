package com.vrs.model;

//import com.vrs.enums.Role;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    // ✅ Positive Test Cases

    @Test
    void testValidUserInitialization() {
        User user = new User();
        user.setId(1L);
        user.setFirstName("Achyutha");
        user.setLastName("Kesam");
        user.setAge(28);
        user.setGender("Male");
        user.setEmployeeId("EMP123");
        user.setEmail("achyutha@example.com");
        user.setPassword("securePassword");
//        user.setRole(Role.ADMIN);

        Branch branch = new Branch();
        branch.setId(101L);
        branch.setName("Main Branch");
        user.setBranch(branch);

        assertEquals(1L, user.getId());
        assertEquals("Achyutha", user.getFirstName());
        assertEquals("Kesam", user.getLastName());
        assertEquals(28, user.getAge());
        assertEquals("Male", user.getGender());
        assertEquals("EMP123", user.getEmployeeId());
        assertEquals("achyutha@example.com", user.getEmail());
        assertEquals("securePassword", user.getPassword());
//        assertEquals(Role.ADMIN, user.getRole());
        assertEquals("Main Branch", user.getBranch().getName());
    }

    // ❌ Negative Test Cases

    @Test
    void testNullFirstName() {
        User user = new User();
        user.setFirstName(null);
        assertNull(user.getFirstName());
    }

    @Test
    void testEmptyLastName() {
        User user = new User();
        user.setLastName("");
        assertEquals("", user.getLastName());
    }

    @Test
    void testNegativeAge() {
        User user = new User();
        user.setAge(-5);
        assertTrue(user.getAge() < 0);
    }

    @Test
    void testInvalidEmailFormat() {
        User user = new User();
        user.setEmail("invalid-email");
        assertEquals("invalid-email", user.getEmail()); // No validation logic yet
    }

    @Test
    void testNullRoleAssignment() {
        User user = new User();
//        user.setRole(null);
//        assertNull(user.getRole());
    }

    @Test
    void testNullBranchAssignment() {
        User user = new User();
        user.setBranch(null);
        assertNull(user.getBranch());
    }
}
