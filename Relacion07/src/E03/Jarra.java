package E03;

public class Jarra {

	private int capacidad;
	private int cantidadAgua;
	
	public Jarra (int capacidad) throws JarraException {
		setCapacidad(capacidad);
		this.cantidadAgua = 0;
	}
	
	public int getCapacidad () {
		return this.capacidad;
	}
	
	public int getCantidadAgua () {
		return this.cantidadAgua;
	}
	
	public void setCapacidad (int capacidadJarra) throws JarraException {
		if (capacidadJarra<=0) {
			throw new JarraException("Error, la jarra no puede tener esa capacidad");
		}
		
		this.capacidad = capacidadJarra;
	}
	
	public void llenarJarra () {
		this.cantidadAgua = this.capacidad;
	}
	
	public void vaciarJarra () {
		this.cantidadAgua = 0;
	}
	
	public void volcarJarra (Jarra jarraDestino) throws JarraException {
		int espacioDisponible = jarraDestino.capacidad-jarraDestino.cantidadAgua;
		
		if (this.cantidadAgua==0) {
			throw new JarraException("Error, no se puede volcar una jarra vacía");
		}
		
		if (jarraDestino.cantidadAgua==jarraDestino.capacidad) {
			throw new JarraException("Error, la jarra destino está llena");
		}
		
		if (this.cantidadAgua<espacioDisponible) {
			jarraDestino.cantidadAgua = jarraDestino.cantidadAgua+this.cantidadAgua;
			this.cantidadAgua = 0;
		}
		else {
			this.cantidadAgua = this.cantidadAgua-espacioDisponible;
			jarraDestino.cantidadAgua = jarraDestino.capacidad;
		}
	}
	
	public String toString () {
		String info = "Capacidad: " + capacidad + "; Cantidad de agua: " + cantidadAgua;
		return info;
	}
}
