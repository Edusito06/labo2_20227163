package com.example.lab2.controllers;

import lombok.Getter;
import lombok.Setter;

public class Mascota {

    @Getter
    @Setter
    private Long id;
    private String nombre;
    private Especie especie;
    private Raza raza;
    private int edad;
    private Long telefono;
    private Estado estado;


}
