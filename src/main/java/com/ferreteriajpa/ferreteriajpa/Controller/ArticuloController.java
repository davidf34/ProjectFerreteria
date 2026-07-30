package com.ferreteriajpa.ferreteriajpa.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ferreteriajpa.ferreteriajpa.DTOs.ArticulosDTO;
import com.ferreteriajpa.ferreteriajpa.Services.ArticuloService;



@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/articulos")
public class ArticuloController {

    @Autowired
    private ArticuloService service;

    @GetMapping
    public List<ArticulosDTO> listar(){
        return service.serv_Consulta();
    }

    @GetMapping("/{id}")
    public ArticulosDTO buscaId(@PathVariable Long id){
        return service.serv_buscaId(id);
    }

    @PostMapping
    public ArticulosDTO insertarArticulo(@RequestBody ArticulosDTO dto){
        return service.serv_Inserta(dto);
    }

    @PutMapping("/{id}")
    public ArticulosDTO actualizaArticulo(@PathVariable Long id, @RequestBody ArticulosDTO dto){
        return service.serv_Actualiza(id, dto);
    }

    @DeleteMapping("/{id}")
    public String borrarArticulos(@PathVariable Long id){
        return service.eliminaArticulos(id);
    }

}
