package com.ejercicio2.ejercicio2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejercicio2.ejercicio2.model.ClienteModel;
import com.ejercicio2.ejercicio2.service.ClienteService;

import java.util.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/v1/vleintes")
public class ClienteController {
    @Autowired
    private ClienteService service;

    @GetMapping("/clientes")
    public List<ClienteModel> obtenerTodos() {
        return service.listarClientes();
    }

    @GetMapping("/correo")
    public ClienteModel eliminarPorCorreo (@PathVariable String correo) {
        return service.eliminarCliente(correo);
    }
    
   
    

    
}
