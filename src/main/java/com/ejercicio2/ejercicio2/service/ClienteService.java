package com.ejercicio2.ejercicio2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ejercicio2.ejercicio2.model.ClienteModel;
import com.ejercicio2.ejercicio2.repository.ClienteRepository;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository repository;

    public List<ClienteModel>listarClientes(){
        return repository.obtenerTodos();
    }

    public ClienteModel crearCliente(ClienteModel cliente){
        return repository.guardar(cliente);
    }

    public boolean eliminarCliente(String correo){
        return repository.eliminarPorCorreo(correo);
    }
}
