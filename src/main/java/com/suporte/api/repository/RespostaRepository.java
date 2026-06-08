package com.suporte.api.repository;

import com.suporte.api.entity.Resposta;
import com.suporte.api.entity.Chamado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RespostaRepository extends JpaRepository<Resposta, Long> {
    List<Resposta> findByChamado(Chamado chamado);
}