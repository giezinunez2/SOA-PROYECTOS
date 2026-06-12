package edu.itq.client.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import edu.itq.client.SumaNumerosClient;

@Configuration
public class SumaClientConfig {

    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        // IMPORTANTE: Este debe ser el paquete donde están Jared y Perez
        marshaller.setContextPath("edu.itq.suma_numeros");
        return marshaller;
    }

    @Bean
    public SumaNumerosClient sumaClient(Jaxb2Marshaller marshaller) {
        SumaNumerosClient client = new SumaNumerosClient();
        client.setDefaultUri("http://localhost:8081/ws");
        client.setMarshaller(marshaller);
        client.setUnmarshaller(marshaller);
        return client;
    }
}