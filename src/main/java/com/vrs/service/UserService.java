package com.vrs.service;

import com.vrs.dto.UserDTO;
import com.vrs.exception.UserControllerException;
import com.vrs.model.Branch;
import com.vrs.model.User;
import com.vrs.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.vrs.security.JwtUtil;
import java.util.Optional;
import java.util.List;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtUtil jwtUtil;
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    public String registerUser(UserDTO dto) {
        logger.info("Attempting to register user: {}", dto.getEmployeeId());

        // Validate mandatory fields
        if (dto.getFirstName() == null || dto.getEmail() == null || dto.getEmployeeId() == null || dto.getPassword() == null) {
            logger.warn("Registration failed: missing mandatory fields for employeeId {}", dto.getEmployeeId());
            throw new UserControllerException("Please update the highlighted mandatory field(s).");
        }

        // Check for duplicate employee ID
        if (userRepository.findByEmployeeId(dto.getEmployeeId()).isPresent()) {
            logger.warn("Registration failed: employeeId {} already exists", dto.getEmployeeId());
            throw new IllegalStateException("Employee ID already exists.");
        }

        try {
            User user = new User();
            user.setFirstName(dto.getFirstName());
            user.setLastName(dto.getLastName());
            user.setAge(dto.getAge());
            user.setGender(dto.getGender());
            user.setEmployeeId(dto.getEmployeeId());
            user.setEmail(dto.getEmail());
            user.setPassword(dto.getPassword());

            Branch branch = new Branch();
            branch.setId(dto.getBranchId());
            user.setBranch(branch);
            user.setRole(dto.getRole());

            userRepository.save(user);
            logger.info("User registered successfully: {}", dto.getEmployeeId());

            return "Your details are submitted successfully";
        } catch (Exception e) {
            logger.error("Error occurred while saving user details for employeeId {}: {}", dto.getEmployeeId(), e.getMessage(), e);
            throw new UserControllerException("An error occurred while saving user details.");
        }
    }
    public String login(String employeeId, String password) {
        if (employeeId == null || password == null) {
            throw new UserControllerException("Employee ID and password must not be null.");
        }

        Optional<User> userOpt = userRepository.findByEmployeeIdAndPassword(employeeId, password);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            return jwtUtil.generateToken(user.getEmployeeId(), user.getRole()); // ✅ Pass both arguments
        } else {
            throw new UserControllerException("Invalid credentials");
        }
    }


    // for testing purpose
    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserControllerException("User not found with ID: " + id));
    }

    public User updateUser(Long id, User updatedUser) {
        User existingUser = getUserById(id);
        existingUser.setFirstName(updatedUser.getFirstName());
        existingUser.setLastName(updatedUser.getLastName());
        existingUser.setAge(updatedUser.getAge());
        existingUser.setGender(updatedUser.getGender());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setEmployeeId(updatedUser.getEmployeeId());
        existingUser.setPassword(updatedUser.getPassword());
        existingUser.setBranch(updatedUser.getBranch());
        existingUser.setRole(updatedUser.getRole());
        return userRepository.save(existingUser);
    }

    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }


}
