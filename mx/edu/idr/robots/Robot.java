package mx.edu.idr.robots;

public class Robot {

	// Propiedades
	private String nombre;
	private String fabricante;
	private boolean estado;
	private double temperatura;
	private double velocidad;
	
	// Constructor
	public Robot( String nombre, String fabricante, boolean estado, double temperatura, double velocidad ) {
		this.nombre = nombre.toUpperCase();
		this.fabricante = fabricante.toUpperCase();
		this.estado = estado;
		this.temperatura = (temperatura < 50.5) ? 60.0 : temperatura;
		this.velocidad = velocidad;
	}// robot

	
	// getters y setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre.toUpperCase();
	}

	public String getFabricante() {
		return fabricante;
	}

	public void setFabricante(String fabricante) {
		this.fabricante = fabricante.toUpperCase();
	}

	public boolean getEstado() {
		if(this.estado) {
			System.out.println("    > Estado: Robot " + this.nombre + " encendido.");
		} else {
			System.out.println("    > Estado: Robot " + this.nombre + " apagado.");
		}		
		return estado;
	}

	public void setEstado(boolean estado) {
		this.estado = estado;
	}

	// TODO Si el estado es apagado, la temperatura será 0.0
	public double getTemperatura() {
		
		double temp;
		
		if( this.estado ) {
			temp = this.temperatura;
		} else {
			temp = 0.0;
		}// else
		
		System.out.println("    > Temperatura actual: " + temp + " °C");
		return temp;
	}

	public void setTemperatura(double temperatura) {
		this.temperatura = (temperatura < 50.5) ? 60.0 : temperatura;
	}

	// TODO Si el estado es apagado, la velocidad será 0.0
	public double getVelocidad() {
		double vel;
		
		if( this.estado ) {
			vel = this.velocidad;
		} else {
			vel = 0.0;
		}// else
		
		System.out.println("    > Velocidad actual: " + vel + " m/s.");
		return vel;
	}

	public void setVelocidad(double velocidad) {
		this.velocidad = velocidad;
	}


	// toString
	@Override
	public String toString() {
		return "Robot [nombre=" + nombre + ", fabricante=" + fabricante + ", estado=" + estado + ", temperatura="
				+ temperatura + ", velocidad=" + velocidad + "]";
	}
	

	
	
	
}// class Robot
