package com.example.demo.service;

import com.example.demo.model.Produto;
import com.example.demo.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    ProdutoRepository produtoRepository;

    public List<Produto> consultarProdutos(){
        List<Produto> lista = new ArrayList<>();
        lista =  produtoRepository.findAll();
        return lista;
    }

    public Optional<Produto> buscarProdutoPorId(Long id){
        Optional<Produto> produto = null;
        produto = Optional.of(produtoRepository.findById(id).get());
        return produto;
    }

    @Transactional(rollbackFor = Exception.class)
    public Produto salvarProduto(Produto produto){
        Produto produtoRetornado = new Produto();
        produtoRetornado = produtoRepository.save(produto);
        return produtoRetornado;
    }

    @Transactional(rollbackFor = Exception.class)
    public void excluirProduto(Long id){
        produtoRepository.deleteById(id);
    }

}
