package com.miempresa.logistica.componente_a.repository;

import com.miempresa.logistica.componente_a.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {}
