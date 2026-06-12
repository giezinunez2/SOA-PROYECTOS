package edu.itq; 

import org.springframework.ws.client.core.support.WebServiceGatewaySupport;


public class MultiplicationClient extends WebServiceGatewaySupport {
	
   	public ResponsePerez obtenerTabla(double numero) {
		RequestJared request = new RequestJared();
		request.setNumero(numero);
		
		System.out.println("Solicitando la tabla del " + numero + "al servidor...");
		
		ResponsePerez response = (ResponsePerez) getWebServiceTemplate()
		        .marshalSendAndReceive("http://localhost:8081/multiplication", request);
					
					return response;
	}

}
