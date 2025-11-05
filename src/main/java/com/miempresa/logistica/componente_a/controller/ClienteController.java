package com.miempresa.logistica.componente_a.controller;

import com.miempresa.logistica.componente_a.model.Cliente;
import com.miempresa.logistica.componente_a.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) { this.service = service; }

    @GetMapping
    public List<Cliente> listar() { return service.findAll(); }

    @PostMapping
    public Cliente crear(@RequestBody Cliente c) { return service.save(c); }

    @GetMapping("/{id}")
    public Cliente obtener(@PathVariable Long id) { return service.findById(id); }
}
