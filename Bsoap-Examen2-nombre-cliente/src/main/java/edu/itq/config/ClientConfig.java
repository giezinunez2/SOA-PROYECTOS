package edu.itq.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import edu.itq.client.ExamenClient;

@Configuration
public class ClientConfig {

    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setContextPath("edu.itq.soap"); 
        return marshaller;
    }

    @Bean
    public ExamenClient examenClient(Jaxb2Marshaller marshaller) {
        ExamenClient client = new ExamenClient();

        client.setDefaultUri("http://localhost:8081/examen");
        client.setMarshaller(marshaller);
        client.setUnmarshaller(marshaller);
        return client;
    }
}