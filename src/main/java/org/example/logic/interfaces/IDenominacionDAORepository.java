/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package org.example.logic.interfaces;

import org.example.model.Denominacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Alien 11
 */
@Repository
public interface IDenominacionDAORepository extends JpaRepository <Denominacion, Integer>{
    
}
