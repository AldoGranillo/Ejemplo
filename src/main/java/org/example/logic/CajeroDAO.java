package org.example.logic;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureParameter;
import jakarta.persistence.StoredProcedureQuery;
import org.example.logic.interfaces.ICajeroDAO;
import org.example.logic.interfaces.ICajeroDAORepository;
import org.example.logic.interfaces.ICajeroDenominacionDAORepository;
import org.example.model.Cajero;
import org.example.model.CajeroDenominacion;
import org.example.model.Denominacion;
import org.example.model.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Repository
public class CajeroDAO implements ICajeroDAO {

    private ICajeroDAORepository cajeroDAORepository;
    private ICajeroDenominacionDAORepository cajeroDenominacionDAORepository;
    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    public void CajeroDAO(ICajeroDAORepository cajeroDAORepository, EntityManager entityManager) {
        this.cajeroDAORepository = cajeroDAORepository;
        this.cajeroDenominacionDAORepository = cajeroDenominacionDAORepository;
        this.entityManager = entityManager;
    }

    @Override
    public Result GetAllCajeros() {
        Result result = new Result();
        try {
            List<Cajero> listaCajero = cajeroDAORepository.findAll();
            result.correct = true;
            result.object = listaCajero;
        } catch (Exception e) {
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            result.exception = e;
        }
        return result;
    }

    @Override
    public Result realizarRetiro(int id, HashMap monto) {
        Result result = new Result();
        try {
            double montoRetiro = Double.parseDouble(monto.get("monto").toString());

            List<CajeroDenominacion> denominacionesCajero = ObtenerInfoCajero(id);
            List<CajeroDenominacion> retiro = new ArrayList<>();
            double cantidadRetiro = montoRetiro;

            if (TotalCajero(denominacionesCajero) >= montoRetiro) {

                for (CajeroDenominacion cajeroDenominacion : denominacionesCajero) {
                    if (cantidadRetiro == 0.0) {
                        break; // ya tengo la cantidad solicitada
                    } else {
                        int Numerobilletes = (int) Math.min(cantidadRetiro / cajeroDenominacion.Denominacion.getCantidadNumero(),
                                cajeroDenominacion.getCantidad());

                        cantidadRetiro -= (cajeroDenominacion.Denominacion.getCantidadNumero() * Numerobilletes);

                        CajeroDenominacion billeteRetira = new CajeroDenominacion();
                        billeteRetira.setCantidad(Numerobilletes);
                        billeteRetira.Denominacion = new Denominacion();
                        billeteRetira.Denominacion.setCantidadNumero(cajeroDenominacion.Denominacion.getCantidadNumero());

                        //para la bd
                        cajeroDenominacion.setCantidad(cajeroDenominacion.getCantidad() - Numerobilletes);
                        cajeroDenominacionDAORepository.save(cajeroDenominacion);

                        if (Numerobilletes != 0) {
                            retiro.add(billeteRetira);
                        }
                    }
                }

                result.errorMessage = "Desgloce de retiro:";
            } else {
                //no se puede
                result.correct = true;
                result.errorMessage = "Fondos insuficientes";
            }


            if (cantidadRetiro != 0) {
                result.correct = true;
            } else {
                result.correct = true;
                result.object = retiro;

            }

        } catch (Exception e) {
            result.correct = false;
            result.errorMessage = e.getLocalizedMessage();
            result.exception = e;
        }
        return result;
    }

    public List<CajeroDenominacion> ObtenerInfoCajero(int id) {
        List<CajeroDenominacion> datosCajero = cajeroDenominacionDAORepository.findAll();
        List<CajeroDenominacion> cajerounico = new ArrayList<>();

        for (CajeroDenominacion cajeroDatos : datosCajero) {
            if (cajeroDatos.Cajero.getIdCajero() == id) {
                cajerounico.add(cajeroDatos);
            }
        }
        return cajerounico;
    }

    public double TotalCajero(List<CajeroDenominacion> datosCajero) {
        double total = 0.0;
        for (CajeroDenominacion dato : datosCajero) {
            total += (dato.getCantidad() * dato.Denominacion.getCantidadNumero());
        }
        return total;
    }


    public int RellenaCajero() {
        try {
            StoredProcedureQuery query = entityManager.createNamedStoredProcedureQuery("RellenarCajero");
            query.setParameter("pIdCajero", 2);
            query.execute();
            return 1;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
