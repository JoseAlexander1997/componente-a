package com.miempresa.logistica.componente_a.service;

import com.miempresa.logistica.componente_a.model.Cliente;
import com.miempresa.logistica.componente_a.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo) {
        this.repo = repo;
    }

    public List<Cliente> findAll() { return repo.findAll(); }
    public Cliente save(Cliente c) { return repo.save(c); }
    public Cliente findById(Long id) { return repo.findById(id).orElse(null); }
}
