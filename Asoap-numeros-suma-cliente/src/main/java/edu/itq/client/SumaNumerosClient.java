package edu.itq.client;

import java.util.List;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;

import edu.itq.suma_numeros.Jared;
import edu.itq.suma_numeros.Perez;

public class SumaNumerosClient extends WebServiceGatewaySupport {

    public Perez solicitarSuma(List<Integer> numeros) {

        Jared request = new Jared();
        request.getNumero().addAll(numeros);

        System.out.println("Enviando petición");

        return (Perez) getWebServiceTemplate()
                .marshalSendAndReceive("http://localhost:8081/ws/suma-numeros", request);
    }
}