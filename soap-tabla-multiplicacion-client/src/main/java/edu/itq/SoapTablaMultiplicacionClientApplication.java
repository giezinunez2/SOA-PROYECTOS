package edu.itq;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class SoapTablaMultiplicacionClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(SoapTablaMultiplicacionClientApplication.class, args);
	}

	@Bean
	CommandLineRunner run(MultiplicationClient client) {
		return args -> {
			double number = 7;
			System.out.println("---- RESULTADO -----");

			ResponsePerez response = client.obtenerTabla(number);
			
			for (Multiplicacion m : response.getTabla().getMultiplicacion()) {
			    System.out.println(m.getOperando1() + " x " + m.getOperando2() + " = " + m.getResultado());
			}
		};
	}
}
