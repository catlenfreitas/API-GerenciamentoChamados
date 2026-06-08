package com.suporte.api.entity;

import com.suporte.api.enums.Prioridade;
import com.suporte.api.enums.StatusChamado;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "chamados")
public class Chamado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false, length = 1000)
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusChamado status = StatusChamado.ABERTO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Prioridade prioridade = Prioridade.MEDIA;

    // Quem abriu o chamado (cliente)
    @ManyToOne                          // muitos chamados podem ter um cliente
    @JoinColumn(name = "cliente_id")    // nome da coluna no banco
    private Usuario cliente;

    // Técnico responsável (pode ser nulo no início)
    @ManyToOne
    @JoinColumn(name = "tecnico_id")
    private Usuario tecnico;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    private String respostaTecnica;

    @Column(nullable = false)
    private LocalDateTime dataAbertura = LocalDateTime.now();

    private LocalDateTime dataAtualizacao;
}