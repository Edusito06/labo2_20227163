package com.example.lab2.controllers;


import jakarta.persistence.*;

@Table
@Entity
public class Shipper {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ShipperID", nullable = false)
    private Integer id;

    @Column(name = "Mascota", nullable = false)
    private String nombre;

    @Column(name = "Especie", nullable = false)
    private Especie especie;

    @Column(name = "Raza", nullable = false)
    private String raza;

    @Column(name = "Edad", nullable = false)
    private int edad;

    @Column(name = "Telefono", nullable = false)
    private Long telefono;

    @Column(name = "Estado", nullable = false)
    private Estado estado;

}
