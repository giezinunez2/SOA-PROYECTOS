package edu.itq;

import java.util.Arrays;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import edu.itq.client.SumaNumerosClient;
import edu.itq.suma_numeros.Perez;

@SpringBootApplication
public class AsoapNumerosSumaClienteApplication {

    public static void main(String[] args) {
        SpringApplication.run(AsoapNumerosSumaClienteApplication.class, args);
    }

    @Bean
    CommandLineRunner ejecutarCliente(SumaNumerosClient sumaClient) {
        return args -> {
            System.out.println("--- INICIANDO PETICIÓN AL SERVIDOR ---");
            
            // Enviamos los números 23, 23, 23, 23
            Perez response = sumaClient.solicitarSuma(Arrays.asList(23, 23, 23, 23));
            
            System.err.println("******************************************");
            System.err.println("RESULTADO DE LA SUMA: " + response.getResultado());
            System.err.println("******************************************");
        };
    }
}