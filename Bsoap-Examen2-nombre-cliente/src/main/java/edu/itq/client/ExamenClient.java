package edu.itq.client;

import org.springframework.ws.client.core.support.WebServiceGatewaySupport;

import edu.itq.soap.JaredRequest;
import edu.itq.soap.PerezResponse;



public class ExamenClient extends WebServiceGatewaySupport {

    public PerezResponse probarServicio(String cadenaTexto) {

        JaredRequest request = new JaredRequest();
        request.setCadena(cadenaTexto);

        System.out.println("\n--- CLIENTE INICIANDO PRUEBA ---");
        System.out.println("Enviando cadena: " + cadenaTexto);

        String uriServidor = "http://localhost:8081/examen";
        
        PerezResponse response = (PerezResponse) getWebServiceTemplate()
                .marshalSendAndReceive(uriServidor, request);

        return response;
    }
}