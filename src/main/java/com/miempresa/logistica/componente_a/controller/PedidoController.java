package com.miempresa.logistica.componente_a.controller;

import com.miempresa.logistica.componente_a.model.Pedido;
import com.miempresa.logistica.componente_a.service.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) { this.service = service; }

    @GetMapping
    public List<Pedido> listar() { return service.findAll(); }

    @PostMapping
    public Pedido crear(@RequestParam Long clienteId, @RequestParam Double total) {
        return service.save(clienteId, total);
    }

    @GetMapping("/{id}")
    public Pedido obtener(@PathVariable Long id) { return service.findById(id); }
}
