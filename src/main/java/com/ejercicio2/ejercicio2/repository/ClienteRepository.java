package com.ejercicio2.ejercicio2.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.ejercicio2.ejercicio2.model.ClienteModel;

@Repository
public class ClienteRepository {
    
    private List<ClienteModel>listaClientes = new ArrayList<>();
    
    public List<ClienteModel>obtenerTodos(){
        return listaClientes;
    }

    public ClienteModel guardar(ClienteModel cliente){
        listaClientes.add(cliente);
        return cliente;
    }

    public boolean eliminarPorCorreo(String correo){
        return listaClientes.removeIf(c -> c.getCorreo().equalsIgnoreCase(correo));
    }

}
