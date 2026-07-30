package com.ferreteriajpa.ferreteriajpa.mapper;

import com.ferreteriajpa.ferreteriajpa.DTOs.ArticulosDTO;
import com.ferreteriajpa.ferreteriajpa.Entity.Articulos;

public class ArticulosMapper {
    public static ArticulosDTO toDTO(Articulos articulo){
        return new ArticulosDTO(articulo.getId(), 
                                articulo.getNombrearticulo(), 
                                articulo.getPrecio(),
                                articulo.getExistencia());
    }

    public static Articulos toEntity(ArticulosDTO dto){
        Articulos articulo = new Articulos();
        articulo.setId(dto.getId());
        articulo.setNombrearticulo(dto.getNombrearticulo());
        articulo.setPrecio(dto.getPrecio());
        articulo.setExistencia(dto.getExistencia());
        return articulo;
        
    }
}
