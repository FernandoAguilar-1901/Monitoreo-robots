package mx.edu.idr.robots;

public class Soldador extends Robot {

	private double temperaturaSoldadura;
	private String tipoSoldadura;
	
	
	
	public Soldador(String nombre, String fabricante, boolean estado, double temperatura, double velocidad,
			double temperaturaSoldadura, String tipoSoldadura) {
		super(nombre, fabricante, estado, temperatura, velocidad);
		this.temperaturaSoldadura = temperaturaSoldadura;
		this.tipoSoldadura = tipoSoldadura;
	}// constructor



	@Override
	public String toString() {
		return "Soldador [temperaturaSoldadura=" + temperaturaSoldadura + ", tipoSoldadura=" + tipoSoldadura
				+ ", Nombre=" + getNombre() + ", getFabricante()=" + getFabricante() + ", getEstado()="
				+ getEstado() + ", getTemperatura()=" + getTemperatura() + ", getVelocidad()=" + getVelocidad() + "]";
	}



	
	
	
	
}// class Soldador
