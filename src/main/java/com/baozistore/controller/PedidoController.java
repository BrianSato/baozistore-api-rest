package com.baozistore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.baozistore.model.Cliente;
import com.baozistore.model.Pedido;
import com.baozistore.model.Produto;
import com.baozistore.repository.ClienteRepository;
import com.baozistore.repository.PedidoRepository;
import com.baozistore.repository.ProdutoRepository;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;
    
    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @PostMapping
    public Pedido criar(@RequestBody Pedido pedido) {

        Cliente cliente = clienteRepository
                .findById(pedido.getCliente().getId())
                .orElse(null);

        Produto produto = produtoRepository
                .findById(pedido.getProduto().getId())
                .orElse(null);

        pedido.setCliente(cliente);
        pedido.setProduto(produto);

        return repository.save(pedido);
    }

    @GetMapping
    public List<Pedido> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Pedido> buscarPorId(@PathVariable Long id) {
        return repository.findById(id);
    }
    
    @PutMapping("/{id}")
    public Pedido atualizar(@PathVariable Long id, @RequestBody Pedido pedidoAtualizado) {

        Pedido pedido = repository.findById(id).orElse(null);

        if (pedido == null) {
            return null;
        }

        pedido.setCliente(pedidoAtualizado.getCliente());
        pedido.setProduto(pedidoAtualizado.getProduto());
        pedido.setQuantidade(pedidoAtualizado.getQuantidade());

        return repository.save(pedido);
    }
    
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
