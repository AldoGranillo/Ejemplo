package org.example.logic.interfaces;

import org.example.model.Cajero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ICajeroDAORepository extends JpaRepository <Cajero, Integer>{
//    @Query("FROM CajeroDenominacion JOIN FETCH Denominacion.denominacion d ORDER BY d.CantidadNumero DESC")
//    List<CajeroDenominacion> findByOrderByIdDenominacionDesc();

}
