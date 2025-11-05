package com.miempresa.logistica.componente_a.service;

import com.miempresa.logistica.componente_a.model.Pedido;
import com.miempresa.logistica.componente_a.repository.PedidoRepository;
import com.miempresa.logistica.componente_a.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository repo;
    private final ClienteRepository clienteRepo;

    public PedidoService(PedidoRepository repo, ClienteRepository clienteRepo) {
        this.repo = repo;
        this.clienteRepo = clienteRepo;
    }

    public List<Pedido> findAll() { return repo.findAll(); }

    public Pedido save(Long clienteId, Double total) {
        var cliente = clienteRepo.findById(clienteId).orElseThrow();
        Pedido p = new Pedido();
        p.setCliente(cliente);
        p.setTotal(total);
        p.setFechaCreacion(LocalDateTime.now());
        return repo.save(p);
    }

    public Pedido findById(Long id) { return repo.findById(id).orElse(null); }
}
