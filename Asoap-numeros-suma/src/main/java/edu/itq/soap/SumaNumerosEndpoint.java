package edu.itq.soap;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import edu.itq.service.SumaNumerosBusiness;
import edu.itq.suma_numeros.Jared;
import edu.itq.suma_numeros.Perez;

@Endpoint
public class SumaNumerosEndpoint {

	private static final String NAMESPACE_URI = "http://itq.edu/suma-numeros";

	private final SumaNumerosBusiness sumaNumerosBusiness;

	public SumaNumerosEndpoint( SumaNumerosBusiness sumaNumerosBusiness) {
		this.sumaNumerosBusiness = sumaNumerosBusiness;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "Jared")
    @ResponsePayload
    public Perez procesarSuma(@RequestPayload Jared request) {
        return sumaNumerosBusiness.sumarNumeros(request);
    }
}