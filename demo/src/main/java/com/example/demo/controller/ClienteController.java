package com.example.demo.controller;

import com.example.demo.model.Cliente;
import com.example.demo.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    ClienteService clienteService;

    @GetMapping(value = "/consultar", produces = "application/json")
    public List<Cliente> consultarClientes(){
        List<Cliente> lista = new ArrayList<>();
        lista = clienteService.consultarClientes();
        return lista;
    }

    @GetMapping(value = "/consultar-por-id/{id}", produces = "application/json")
    public Optional <Cliente> consultarClientePorId(@PathVariable("id") Long id) {

        Optional<Cliente> cliente = null;
        try{
            cliente = clienteService.buscarClientePorId(id);
        }catch (Exception e){
           System.out.println("Erro ao buscar cliente por id" + e.getMessage());
        }
        return cliente;
    }

    @PostMapping(value = "/cadastrar", produces = "application/json")
    public Cliente cadastrarCliente(@RequestBody Cliente cliente){
        Cliente clienteSalvo = new Cliente();
        clienteSalvo =  clienteService.salvarCliente(cliente);
        return clienteSalvo;
    }

    @PutMapping(value = "/atualizar", produces = "application/json")
    public Cliente atualizarCliente(@RequestBody Cliente cliente){
        Cliente clienteAlterado = new Cliente();
        clienteAlterado =  clienteService.salvarCliente(cliente);
        return clienteAlterado;
    }

    @DeleteMapping(value = "/excluir/{id}", produces = "application/json")
    public String excluirCliente(@PathVariable("id") Long id){
        String resposta = "";
        try{
            clienteService.excluirCliente(id);
            resposta = "Cliente excluído com sucesso";
        }catch (Exception e){
            resposta = "Erro ao excluir cliente: " + e.getMessage();
        }
        return resposta;
    }
}
