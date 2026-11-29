package br.com.baozi.controller;

import br.com.baozi.model.*;
import br.com.baozi.repository.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;
import java.net.URI;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoRepository pedidos;
    private final ClienteRepository clientes;
    private final ProdutoRepository produtos;

    public PedidoController(PedidoRepository pedidos, ClienteRepository clientes, ProdutoRepository produtos) {
        this.pedidos = pedidos;
        this.clientes = clientes;
        this.produtos = produtos;
    }

    public record Entrada(@NotNull @Positive Long clienteId, @NotNull @Positive Long produtoId, @NotNull @Positive Integer quantidade) {}

    @PostMapping
    public ResponseEntity<Pedido> criar(@Valid @RequestBody Entrada dados) {
        Cliente cliente = clientes.findById(dados.clienteId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente inexistente"));
        Produto produto = produtos.findById(dados.produtoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto inexistente"));
        if (!produto.getEstoque()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Produto indisponível");
        }
        Pedido salvo = pedidos.save(new Pedido(cliente, produto, dados.quantidade()));
        return ResponseEntity.created(URI.create("/pedidos/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public List<Pedido> listar() {
        return pedidos.findAll();
    }

    @GetMapping("/{id}")
    public Pedido consultar(@PathVariable Long id) {
        return pedidos.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido inexistente"));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        pedidos.delete(consultar(id));
    }
}
