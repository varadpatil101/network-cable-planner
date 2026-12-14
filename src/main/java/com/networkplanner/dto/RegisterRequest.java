package com.networkplanner.dto;
import lombok.Data;
import javax.validation.constraints.*;
@Data public class RegisterRequest { @NotBlank @Size(min=3,max=50) private String username; @NotBlank @Size(min=4,max=100) private String password; }
