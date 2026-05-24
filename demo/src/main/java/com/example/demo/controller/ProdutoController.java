package com.example.demo.controller;

import com.example.demo.model.Produto;
import com.example.demo.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

    @Autowired
    ProdutoService produtoService;

    @GetMapping(value = "/consultar", produces = "application/json")
    public List<Produto> consultarProdutos() {
        List<Produto> lista = new ArrayList<>();
        lista = produtoService.consultarProdutos();
        return lista;
    }


    @GetMapping(value = "consultar-por-id/{id}", produces = "application/json")
    public Optional<Produto> consultarProdutoPorId(@PathVariable("id") Long id) {
        Optional<Produto> produto = null;
        try {
            produto = produtoService.buscarProdutoPorId(id);
        } catch (Exception e) {
            System.out.println("Erro ao buscar produto por id: " + e.getMessage());
        }
        return produto;
    }

        @PostMapping(value = "/cadastrar", produces = "application/json")
    public Produto cadastrarProduto(@RequestBody Produto produto) {
            Produto produtoSalvo = new Produto();
            produtoSalvo = produtoService.salvarProduto(produto);
            System.out.println("Produto salvo com sucesso");
            return produtoSalvo;
        }

        @PutMapping(value = "/atualizar", produces = "application/json")
        public Produto atualizarProduto(@RequestBody Produto produto) {
            Produto produtoAlterado = new Produto();
            produtoAlterado = produtoService.salvarProduto(produto);
            return produtoAlterado;
        }

        @DeleteMapping(value = "/excluir/{id}", produces = "application/json")
        public String excluirProduto(@PathVariable("id") Long id) {
            String resposta;
            try {
                produtoService.excluirProduto(id);
                resposta = "Produto excluído com sucesso";
            } catch (Exception e) {
                resposta = "Erro ao excluir produto: " + e.getMessage();
            }
            return resposta;

        }

}
