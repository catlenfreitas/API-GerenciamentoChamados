package com.suporte.api.repository;

import com.suporte.api.entity.Chamado;
import com.suporte.api.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
    List<Chamado> findByCliente(Usuario cliente);
    List<Chamado> findByTecnico(Usuario tecnico);
}