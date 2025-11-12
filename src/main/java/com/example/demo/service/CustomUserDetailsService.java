package com.example.demo.service;

import com.example.demo.domain.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmailNative(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + username));

        List<SimpleGrantedAuthority> authorities = getUserAuthorities(user);

        return createUserDetails(user);
    }

    private UserDetails createUserDetails(User user) {
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail().getValue())
                .password(user.getPassword())
                .roles(user.getRoles().name()) // Converte o enum para role
                .build();
    }

    private List<SimpleGrantedAuthority> getUserAuthorities(User user) {
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();

        // Adiciona a role do usuário (ex: "ROLE_ADMIN" ou "ROLE_USER")
        authorities.add(new SimpleGrantedAuthority("ROLE_" + user.getRoles().name()));

        return authorities;
    }
}
