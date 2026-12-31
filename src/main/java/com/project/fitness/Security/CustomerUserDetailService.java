package com.project.fitness.Security;

import com.project.fitness.Repository.UserRepository;
import com.project.fitness.model.user;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor

public abstract class CustomerUserDetailService  implements UserDetailsManager {


    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        user User =userRepository.findByEmail(email);
        if(User == null){
            throw new RuntimeException("User not found" + email);
        }
        return org.springframework.security.core.userdetails.User.builder()
                .username(User.getEmail())
                .password(User.getPassword())
                .roles(User.getRole().name())
                .build();
    }


}