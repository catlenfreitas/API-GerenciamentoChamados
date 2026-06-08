package com.suporte.api.controller;

import com.suporte.api.entity.Chamado;
import com.suporte.api.entity.Usuario;
import com.suporte.api.enums.StatusChamado;
import com.suporte.api.service.ChamadoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/chamados")
@RequiredArgsConstructor
public class ChamadoController {

    private final ChamadoService chamadoService;

    @PostMapping
    public ResponseEntity<Chamado> criar(@RequestBody Chamado chamado,
                                          @AuthenticationPrincipal Usuario usuario) {
        chamado.setCliente(usuario);
        return ResponseEntity.ok(chamadoService.salvar(chamado));
    }

    @GetMapping
    public ResponseEntity<List<Chamado>> listar(@AuthenticationPrincipal Usuario usuario) {
        return ResponseEntity.ok(chamadoService.listarPorUsuario(usuario));
    }

    @GetMapping("/meus")
    public ResponseEntity<List<Chamado>> meusChamados(@AuthenticationPrincipal Usuario usuario) {
        return ResponseEntity.ok(chamadoService.listarPorUsuario(usuario));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chamado> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(chamadoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Chamado> atualizar(@PathVariable Long id,
                                              @RequestBody Chamado chamado,
                                              @AuthenticationPrincipal Usuario usuario) {
        return ResponseEntity.ok(chamadoService.atualizar(id, chamado, usuario));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Chamado> alterarStatus(@PathVariable Long id,
                                                  @RequestParam StatusChamado status,
                                                  @AuthenticationPrincipal Usuario usuario) {
        Chamado chamado = chamadoService.buscarPorId(id);
        chamado.setStatus(status);
        return ResponseEntity.ok(chamadoService.atualizar(id, chamado, usuario));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id,
                                         @AuthenticationPrincipal Usuario usuario) {
        chamadoService.deletar(id, usuario);
        return ResponseEntity.noContent().build();
    }
}