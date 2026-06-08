package com.suporte.api.controller;

import com.suporte.api.dto.LoginRequest;
import com.suporte.api.dto.LoginResponse;
import com.suporte.api.dto.RegisterRequest;
import com.suporte.api.entity.Usuario;
import com.suporte.api.enums.PerfilUsuario;
import com.suporte.api.security.JwtService;
import com.suporte.api.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioService usuarioService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        Usuario usuario = new Usuario();
        usuario.setNome(request.getNome());
        usuario.setEmail(request.getEmail());
        usuario.setSenha(request.getSenha());
        usuario.setPerfil(request.getPerfil() != null ? request.getPerfil() : PerfilUsuario.CLIENTE);

        Usuario salvo = usuarioService.salvar(usuario);
        return ResponseEntity.ok("Usuário cadastrado: " + salvo.getNome());
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            Usuario usuario = usuarioService.buscarPorEmail(request.getEmail());

            if (!passwordEncoder.matches(request.getSenha(), usuario.getSenha())) {
                return ResponseEntity.status(401).body("Senha incorreta!");
            }

            if (!usuario.getAtivo()) {
                return ResponseEntity.status(403).body("Usuário inativo!");
            }

            String token = jwtService.gerarToken(
                usuario.getEmail(),
                usuario.getPerfil().name()
            );

            return ResponseEntity.ok(new LoginResponse(
                token,
                "Bearer",
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getPerfil().name()
            ));

        } catch (Exception e) {
            return ResponseEntity.status(401).body("Email não encontrado!");
        }
    }
}