package org.example.controlador;

import org.apache.coyote.Response;
import org.example.logic.CajeroDAO;
import org.example.model.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/cajero")
@CrossOrigin(origins = "http://localhost:4200")
public class CajeroController {

    private CajeroDAO cajeroDAO;

    @Autowired
    public CajeroController(CajeroDAO cajeroDAO) {
        this.cajeroDAO = cajeroDAO;
    }


    @GetMapping("/listaCajeros")
    public ResponseEntity<Result> getAllCajeros(){
        Result result = cajeroDAO.GetAllCajeros();
        if(result.correct){
            return ResponseEntity.ok().body(result);
        }
        return ResponseEntity.badRequest().body(result);
    }


    @PostMapping("/retirar/{id}")
    public ResponseEntity<Result> retirarCajero(@PathVariable int id, @RequestBody HashMap<String, Double> monto){
        Result result = cajeroDAO.realizarRetiro(id, monto);
        if(!result.correct){
            return ResponseEntity.badRequest().body(result);
        }
        return ResponseEntity.ok().body(result);
    }


    //Este lo unico que va hacer es ejecutar un sp para rellenar el cajero para no tener que hacerlo desde bd
    @GetMapping("/rellenarCajero")
    public void rellenaCajero(){
        int status = cajeroDAO.RellenaCajero();
        if(status==0){
            System.out.println("No se puede rellenar cajero");
        }
        System.out.println("Se relleno el cajero");
    }
}
