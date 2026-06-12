package edu.itq.service;

import java.util.List;
import org.springframework.stereotype.Service;

import edu.itq.suma_numeros.Jared;
import edu.itq.suma_numeros.Perez;

@Service
public class SumaNumerosBusiness {

    public Perez sumarNumeros(Jared request) {
        
        List<Integer> listaNumeros = request.getNumero();
        Integer suma = 0;
        
        for (Integer numero : listaNumeros) {
            suma += numero;
        }
        
        Perez response = new Perez();
        response.setResultado(suma);
        
        return response;
    }
}