package com.vrs.security;

import com.vrs.model.User;
import com.vrs.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String employeeId) throws UsernameNotFoundException {
        User user = userRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with employeeId: " + employeeId));

        UserDetails userDetails= org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmployeeId())
                        .password(user.getPassword())
                                .roles(user.getRole())
                                        .build();
        return userDetails;
//                user.getEmployeeId(),
//                user.getPassword(),
//
//
//                Collections.emptyList()
 //       );

    }


}


