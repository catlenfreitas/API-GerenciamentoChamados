package com.suporte.api.entity;

import com.suporte.api.enums.PerfilUsuario;
import jakarta.persistence.*;
import lombok.Data;

@Data                          // Lombok: gera getters, setters, toString
@Entity                        // diz que essa classe é uma tabela
@Table(name = "usuarios")      // nome da tabela no banco
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // auto incremento
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)  // email não pode repetir
    private String email;

    @Column(nullable = false)
    private String senha;

    @Enumerated(EnumType.STRING)   // salva como texto no banco ex: "ADMIN"
    @Column(nullable = false)
    private PerfilUsuario perfil;

    @Column(nullable = false)
    private Boolean ativo = true;  // começa ativo por padrão
}