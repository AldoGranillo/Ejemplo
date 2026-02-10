/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.model;

import jakarta.persistence.*;

/**
 *
 * @author Alien 11
 */
@Entity
public class Cajero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcajero")
    private int IdCajero;

    @Column(name = "nombrecajero")
    private String NombreCajero;
    
    @Column(name = "ubicacion")
    private String Ubicacion;

    public Cajero() {
    }

    public int getIdCajero() {
        return IdCajero;
    }

    public void setIdCajero(int idCajero) {
        IdCajero = idCajero;
    }

    public String getNombreCajero() {
        return NombreCajero;
    }

    public void setNombreCajero(String nombreCajero) {
        NombreCajero = nombreCajero;
    }

    public String getUbicacion() {
        return Ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        Ubicacion = ubicacion;
    }
}
