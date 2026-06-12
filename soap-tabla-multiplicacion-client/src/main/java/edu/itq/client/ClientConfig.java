package edu.itq.client;

import org.springframework.context.annotation.Bean;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.context.annotation.Configuration;

import edu.itq.MultiplicationClient;
@Configuration
public class ClientConfig {
	
	@Bean 
	public Jaxb2Marshaller marshaller() {
		Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
		marshaller.setContextPath("edu.itq");
		return marshaller;
	}
	
	@Bean
	public MultiplicationClient multiplicationClient(Jaxb2Marshaller marshaller) {
		MultiplicationClient client = new MultiplicationClient();
		client.setDefaultUri("http://localhost:8081/multiplication");
		client.setMarshaller(marshaller);
		client.setUnmarshaller(marshaller);
		return client;
	}
}
