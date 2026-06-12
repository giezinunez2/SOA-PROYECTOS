package edu.itq;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import edu.itq.client.ExamenClient;
import edu.itq.soap.PerezResponse;

@SpringBootApplication
public class BsoapExamen2NombreClienteApplication {

	public static void main(String[] args) {
		SpringApplication.run(BsoapExamen2NombreClienteApplication.class, args);
	}
	@Bean
    CommandLineRunner ejecutarPrueba(ExamenClient cliente) {
        return args -> {
            String datosPrueba = "Perez, Nuñez, Jared Giezi";
            
            PerezResponse respuesta = cliente.probarServicio(datosPrueba);

            System.out.println("--- RESPUESTA RECIBIDA DEL SERVIDOR ---");
            System.out.println("Apellido Paterno (Perez): " + respuesta.getPerez());
            System.out.println("Apellido Materno (Nunez): " + respuesta.getNunez());
            System.out.println("Nombres (Jared): " + respuesta.getJared());
            System.out.println("---------------------------------------\n");
        };
    }
}

