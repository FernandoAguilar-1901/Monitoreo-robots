package mx.edu.idr;

import mx.edu.idr.robots.Robot;
import mx.edu.idr.robots.Soldador;

public class Main {

	public static void main(String[] args) {
		Soldador alpha = new Soldador("Alpha 1e", "ubtech", true, 50.3, 10.5, 370.0, "SMAW/electrodo revestido"); // Objeto
		Robot beta = new Robot("Beta 1f", "tesla", false, 62.3, 11.4); // Instancia


		System.out.println( alpha );
		
		

	}// main
}// class Main
