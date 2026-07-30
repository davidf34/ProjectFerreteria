package com.ferreteriajpa.ferreteriajpa.Services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ferreteriajpa.ferreteriajpa.DTOs.ArticulosDTO;
import com.ferreteriajpa.ferreteriajpa.Entity.Articulos;
import com.ferreteriajpa.ferreteriajpa.Repository.Repo_Articulos;
import com.ferreteriajpa.ferreteriajpa.mapper.ArticulosMapper;

@Service
public class ArticuloService {
    @Autowired
    private Repo_Articulos repo;

    public List<ArticulosDTO> serv_Consulta(){
        return repo.findAll().stream().map(ArticulosMapper::toDTO)
                .collect(Collectors.toList());
        
    }

    public ArticulosDTO serv_buscaId(Long id){
        
        Articulos articuloporId = repo.findById(id)
                                    .orElseThrow(() -> new RuntimeException("Articulo no encontrado con id: " + id));
        
        return ArticulosMapper.toDTO(articuloporId);
    }

    public ArticulosDTO serv_Inserta(ArticulosDTO dto){
        Articulos articulo = ArticulosMapper.toEntity(dto);
        Articulos insertado = repo.save(articulo);
        return ArticulosMapper.toDTO(insertado);
    }

    public ArticulosDTO serv_Actualiza(Long id, ArticulosDTO dto){
        Optional<Articulos> existe = repo.findById(id);

        if (existe.isPresent()) {
            Articulos articulo = existe.get();
            articulo.setNombrearticulo(dto.getNombrearticulo());
            articulo.setPrecio(dto.getPrecio());
            articulo.setExistencia(dto.getExistencia());
            
            Articulos actualizado = repo.save(articulo);
            return ArticulosMapper.toDTO(actualizado);
            
        }else{
            throw new RuntimeException("Articulo no encontrado con id: " + id);
        }
    }

    public String eliminaArticulos(Long id){
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Articulo eliminado correctamente";
        }else{
            return "No se encontró articulo con id: " + id;
        }
    }

}
