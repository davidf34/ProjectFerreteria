package com.ferreteriajpa.ferreteriajpa.DTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter
@AllArgsConstructor
@ToString
public class ArticulosDTO {
    private Long id;
    private String nombrearticulo;
    private double precio;
    private Integer existencia;

}
