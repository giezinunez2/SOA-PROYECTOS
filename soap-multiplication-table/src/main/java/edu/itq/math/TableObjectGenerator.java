package edu.itq.math;

import java.util.List;
import org.springframework.stereotype.Service;

import edu.itq.multiplication.RequestJared;
import edu.itq.multiplication.ResponsePerez;
import edu.itq.multiplication.Multiplicacion;

/**
 * Capa de negocio, se instancia con @Service para publicarlo
 * en el contexto de Spring y poder inyectarlo en el endpoint.
 */
@Service
public class TableObjectGenerator {

    /**
     * Genera una tabla de multiplicación para un número dado.
     * @param requestJared Contiene el número de la tabla a generar.
     * @return La tabla de multiplicación generada.
     */
    public ResponsePerez generarTabla(RequestJared requestJared) {
        ResponsePerez responsePerez = new ResponsePerez();
        
        // ¡Aquí está la corrección principal! 
        // Se instancia la clase interna de esta forma:
        ResponsePerez.Tabla tabla = new ResponsePerez.Tabla();
        
        List<Multiplicacion> multiplicaciones = tabla.getMultiplicacion();
        double numero = requestJared.getNumero();
        
        for (int i = 1; i <= 10; i++) {
            Multiplicacion multiplicacion = new Multiplicacion();
            multiplicacion.setOperando1(numero);
            multiplicacion.setOperando2(i);
            multiplicacion.setResultado(numero * i);
            multiplicaciones.add(multiplicacion);
        }
        
        responsePerez.setTabla(tabla);
        return responsePerez;
    }
}
