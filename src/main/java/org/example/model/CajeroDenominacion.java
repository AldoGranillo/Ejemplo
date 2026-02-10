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
@Table(name="CAJERODENOMINACION")
public class CajeroDenominacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcajerodenominacion")
    private int IdCajeroDenominacion;

    @Column(name = "cantidad")
    private int Cantidad;

    @ManyToOne
    @JoinColumn(name = "iddenominacion")
    public Denominacion Denominacion;

    @ManyToOne
    @JoinColumn(name="idcajero")
    public Cajero Cajero;

    public CajeroDenominacion() {
    }
    

    public int getIdCajeroDenominacion() {
        return IdCajeroDenominacion;
    }

    public void setIdCajeroDenominacion(int IdCajeroDenominacion) {
        this.IdCajeroDenominacion = IdCajeroDenominacion;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int Cantidad) {
        this.Cantidad = Cantidad;
    }

    public Denominacion getDenominacion() {
        return Denominacion;
    }

    public void setDenominacion(Denominacion Denominacion) {
        this.Denominacion = Denominacion;
    }

    public Cajero getCajero() {
        return Cajero;
    }

    public void setCajero(Cajero Cajeros) {
        this.Cajero = Cajeros;
    }
    
    
}
