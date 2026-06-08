package com.suporte.api.dto;

import com.suporte.api.enums.PerfilUsuario;
import lombok.Data;

@Data
public class RegisterRequest {
    private String nome;
    private String email;
    private String senha;
    private PerfilUsuario perfil;
}