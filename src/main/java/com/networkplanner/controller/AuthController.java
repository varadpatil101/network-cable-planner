package com.networkplanner.controller;
import com.networkplanner.dto.RegisterRequest;
import com.networkplanner.entity.AppUser;
import com.networkplanner.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller @RequiredArgsConstructor public class AuthController {
 private final AppUserRepository users; private final PasswordEncoder encoder;
 @GetMapping("/login") String login(){return "login";}
 @GetMapping("/register") String registration(Model m){m.addAttribute("form",new RegisterRequest());return "register";}
 @PostMapping("/register") String register(@ModelAttribute("form") RegisterRequest form,Model m){if(users.findByUsername(form.getUsername()).isPresent()){m.addAttribute("error","That username is already taken.");return "register";}users.save(AppUser.builder().username(form.getUsername()).password(encoder.encode(form.getPassword())).build());return "redirect:/login?registered";}
}
