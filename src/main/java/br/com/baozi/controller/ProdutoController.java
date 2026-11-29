package br.com.baozi.controller;

import java.math.BigDecimal;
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
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoRepository produtos;

    public ProdutoController(ProdutoRepository produtos) {
        this.produtos = produtos;
    }

    public record Entrada(@NotBlank @Size(max = 100) String nome, @NotNull @Positive @Digits(integer = 8, fraction = 2) BigDecimal preco, @NotNull Boolean estoque) {}

    @PostMapping
    public ResponseEntity<Produto> criar(@Valid @RequestBody Entrada dados) {
        Produto salvo = produtos.save(new Produto(dados.nome(), dados.preco(), dados.estoque()));
        return ResponseEntity.created(URI.create("/produtos/" + salvo.getId())).body(salvo);
    }

    @GetMapping
    public List<Produto> listar() {
        return produtos.findAll();
    }

    @GetMapping("/{id}")
    public Produto consultar(@PathVariable Long id) {
        return produtos.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto inexistente"));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        produtos.delete(consultar(id));
    }
}
