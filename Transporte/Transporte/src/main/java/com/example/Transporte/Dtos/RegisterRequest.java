package com.example.Transporte.Dtos;

import com.example.Transporte.Entity.Rol;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
    private String username;
    private String password;
    private Rol rol;
}