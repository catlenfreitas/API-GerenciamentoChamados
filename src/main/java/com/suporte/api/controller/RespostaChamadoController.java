package com.suporte.api.controller;

import com.suporte.api.entity.Resposta;
import com.suporte.api.entity.Usuario;
import com.suporte.api.service.RespostaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/chamados/{chamadoId}/respostas")
@RequiredArgsConstructor
public class RespostaChamadoController {

    private final RespostaService respostaService;

    @PostMapping
    public ResponseEntity<Resposta> criar(@PathVariable Long chamadoId,
                                           @RequestBody Resposta resposta,
                                           @AuthenticationPrincipal Usuario usuario) {
        return ResponseEntity.ok(respostaService.salvar(chamadoId, resposta, usuario));
    }

    @GetMapping
    public ResponseEntity<List<Resposta>> listar(@PathVariable Long chamadoId) {
        return ResponseEntity.ok(respostaService.listarPorChamado(chamadoId));
    }
}