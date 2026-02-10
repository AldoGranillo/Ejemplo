/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package org.example.logic.interfaces;


import org.example.model.Result;

import java.util.HashMap;

/**
 *
 * @author Alien 11
 */
public interface ICajeroDAO {
    public Result GetAllCajeros();
    public Result realizarRetiro(int id, HashMap<String, Double>  monto);
}
