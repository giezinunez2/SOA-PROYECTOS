package edu.itq.soap;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import edu.itq.math.TableObjectGenerator;
import edu.itq.multiplication.RequestJared;
import edu.itq.multiplication.ResponsePerez;

/**
 * Clase Boundary, expone el servicio web SOAP.
 */
@Endpoint
public class MultiplicationEndpoint {
    
    /** Inyectamos la capa de negocio para generar la tabla de multiplicación. */
    @Autowired
    private TableObjectGenerator tableObjectGenerator;

	private static final String NAMESPACE_URI = "http://itq.edu/multiplication";

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "RequestJared")
	@ResponsePayload
	public ResponsePerez generateTable(@RequestPayload RequestJared requestJared) {
		ResponsePerez responsePerez = tableObjectGenerator.generarTabla(requestJared);
		return responsePerez;
	}
}