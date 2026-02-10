package org.example.model;

import jakarta.persistence.*;

@Entity
@NamedStoredProcedureQueries({
        @NamedStoredProcedureQuery(
                name = "RellenarCajero",
                //el mismo para evitar problemas de mapeo o conversion
                procedureName = "RellenarCajero",
                parameters = {
                        @StoredProcedureParameter(mode = ParameterMode.IN,name = "pIdCajero", type=Long.class),
                }
        )
})
public class RellenarCajero {
    @Id
    private Long id;


}
