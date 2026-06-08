package com.suporte.api.service;

import com.suporte.api.entity.Chamado;
import com.suporte.api.entity.Resposta;
import com.suporte.api.entity.Usuario;
import com.suporte.api.repository.ChamadoRepository;
import com.suporte.api.repository.RespostaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RespostaService {

    private final RespostaRepository respostaRepository;
    private final ChamadoRepository chamadoRepository;

    public Resposta salvar(Long chamadoId, Resposta resposta, Usuario autor) {
        Chamado chamado = chamadoRepository.findById(chamadoId)
            .orElseThrow(() -> new RuntimeException("Chamado não encontrado!"));
        resposta.setChamado(chamado);
        resposta.setAutor(autor);
        resposta.setDataCriacao(LocalDateTime.now());
        return respostaRepository.save(resposta);
    }

    public List<Resposta> listarPorChamado(Long chamadoId) {
        Chamado chamado = chamadoRepository.findById(chamadoId)
            .orElseThrow(() -> new RuntimeException("Chamado não encontrado!"));
        return respostaRepository.findByChamado(chamado);
    }
}