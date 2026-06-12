package edu.itq.soap;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import mx.edu.itq.examen.JaredRequest;
import mx.edu.itq.examen.PerezResponse;

@Endpoint
public class CountryEndpoint {

    private static final String NAMESPACE_URI = "http://itq.edu.mx/examen";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "JaredRequest")
    @ResponsePayload
    public PerezResponse procesarExamen(@RequestPayload JaredRequest request) {
        
        PerezResponse response = new PerezResponse();
        
        String[] partes = request.getCadena().split(",");
        
        response.setPerez(partes[0].trim());
        response.setNunez(partes[1].trim());
        response.setJared(partes[2].trim());
        
        return response;
    }
}