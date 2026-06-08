package com.suporte.api.service;

import com.suporte.api.entity.Chamado;
import com.suporte.api.entity.Usuario;
import com.suporte.api.enums.PerfilUsuario;
import com.suporte.api.enums.StatusChamado;
import com.suporte.api.repository.ChamadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;

    public Chamado salvar(Chamado chamado) {
        chamado.setDataAbertura(LocalDateTime.now());
        chamado.setStatus(StatusChamado.ABERTO);
        return chamadoRepository.save(chamado);
    }

    public List<Chamado> listarPorUsuario(Usuario usuario) {
        if (usuario.getPerfil() == PerfilUsuario.CLIENTE) {
            return chamadoRepository.findByCliente(usuario);
        }
        return chamadoRepository.findAll();
    }

    public Chamado buscarPorId(Long id) {
        return chamadoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Chamado não encontrado!"));
    }

    public Chamado atualizar(Long id, Chamado dados, Usuario usuarioLogado) {
        Chamado chamado = buscarPorId(id);

        if (usuarioLogado.getPerfil() == PerfilUsuario.CLIENTE) {
            if (!chamado.getCliente().getId().equals(usuarioLogado.getId())) {
                throw new RuntimeException("Acesso negado!");
            }
            if (chamado.getStatus() == StatusChamado.FINALIZADO) {
                throw new RuntimeException("Chamado já finalizado!");
            }
            chamado.setDescricao(dados.getDescricao());
        } else {
            chamado.setTitulo(dados.getTitulo());
            chamado.setDescricao(dados.getDescricao());
            chamado.setStatus(dados.getStatus());
            chamado.setPrioridade(dados.getPrioridade());
            chamado.setRespostaTecnica(dados.getRespostaTecnica());
        }

        chamado.setDataAtualizacao(LocalDateTime.now());
        return chamadoRepository.save(chamado);
    }

    public void deletar(Long id, Usuario usuarioLogado) {
        Chamado chamado = buscarPorId(id);
        if (usuarioLogado.getPerfil() == PerfilUsuario.CLIENTE) {
            if (!chamado.getCliente().getId().equals(usuarioLogado.getId())) {
                throw new RuntimeException("Acesso negado!");
            }
        }
        chamadoRepository.deleteById(id);
    }
}