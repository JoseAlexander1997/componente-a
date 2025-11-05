package com.miempresa.logistica.componente_a.repository;

import com.miempresa.logistica.componente_a.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {}
