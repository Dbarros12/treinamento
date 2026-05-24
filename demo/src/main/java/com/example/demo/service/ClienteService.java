package com.example.demo.service;

import com.example.demo.model.Cliente;
import com.example.demo.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    ClienteRepository clienteRepository;

    public List<Cliente> consultarClientes(){

        List<Cliente> lista = new ArrayList<>();

        lista = clienteRepository.findAll();

        return  lista;
    }

    public Optional<Cliente> buscarClientePorId(Long id){

        Optional<Cliente> cliente = null;
        cliente = Optional.of(clienteRepository.findById(id).get());
        return cliente;
    }

    @Transactional(rollbackFor = Exception.class)
    public Cliente salvarCliente(Cliente cliente){
        Cliente clienteRetornado = new Cliente();
        clienteRetornado = clienteRepository.save(cliente);
        return clienteRetornado;
    }

    @Transactional(rollbackFor = Exception.class)
    public void excluirCliente(Long id){
        clienteRepository.deleteById(id);
    }

}
