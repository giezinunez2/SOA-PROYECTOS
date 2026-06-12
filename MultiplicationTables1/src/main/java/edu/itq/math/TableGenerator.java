package edu.itq.math;



public class TableGenerator {
	
	
	 public String[] generarTabla(int numero) {
	        String[] tablaGenerada = new String[10];
	        for (int i = 1; i <= 10; i ++) {
	            tablaGenerada[i - 1] = i + " x " + numero + " = " + (i * numero);
	        }
	        
	        return tablaGenerada ;
	    }
	    
	    public String[][] generarTablas(int... numeros) {
	        String[][] tablas = new String[numeros.length][];
	        int index = 0;
	        for (int numero: numeros) {
	            String[] tabla = generarTabla(numero);
	            tablas[index++] = tabla;
	        }
	        
	        return tablas;
	    }
	    
	}


	

