package com.networkplanner.service;
import com.networkplanner.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
@Service @RequiredArgsConstructor public class CustomUserDetailsService implements UserDetailsService {
 private final AppUserRepository users;
 public UserDetails loadUserByUsername(String username) { com.networkplanner.entity.AppUser user=users.findByUsername(username).orElseThrow(()->new UsernameNotFoundException(username)); return User.withUsername(user.getUsername()).password(user.getPassword()).roles("USER").build(); }
}
