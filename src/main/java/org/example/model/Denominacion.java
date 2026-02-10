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
public class Denominacion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="iddenominacion")
    private int IdDenominacion;
    
    @Column(name="cantidadnumero")
    private Double CantidadNumero;
    
    @Column(name="tipo")
    private String Tipo;

    public Denominacion() {
    }

    public int getIdDenominacion() {
        return IdDenominacion;
    }

    public void setIdDenominacion(int IdDenominacion) {
        this.IdDenominacion = IdDenominacion;
    }

    public Double getCantidadNumero() {
        return CantidadNumero;
    }

    public void setCantidadNumero(Double CantidadNumero) {
        this.CantidadNumero = CantidadNumero;
    }

    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }
    
    
}
