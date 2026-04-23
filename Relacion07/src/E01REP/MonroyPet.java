package E01REP;

public class MonroyPet {

	public static final int TIEMPO_MAX_JUGAR = 100;
	public static final int PUNTOS_POR_MINUTO_JUGADO = 3;
	public static final int MAX_MINUTOS_JUGAR = 20;
	public static final int PRECIO_COMIDA = 30;
	public static final int COMIDA_INICIAL = 2;
	public static final int PUNTOS_INCIALES = 0;
	
	private String nombre;
	private String tipo;
	private int puntos;
	private int comida;
	private String tipoComida;
	
	private static int totalJugadoEntreTodasMascotas = 0;

	public MonroyPet (String nombre, String tipo) throws MonroyPetException {
		
		if (tipo.equals("PERRO")==false && tipo.equals("GATO")==false) {
			throw new MonroyPetException("Tipo de mascota incorrecto");
		}
		
		this.nombre = nombre;
		this.tipo = tipo;
		this.puntos = PUNTOS_INCIALES;
		this.comida = COMIDA_INICIAL;	
	}
	
	public String getNombre () {
		return nombre;
	}
	
	public String getTipo () {
		return tipo;
	}
	
	public int getComida () {
		return comida;
	}
	
	public int getPuntos () {
		return puntos;
	}
	
	public void setNombre (String nombre) throws MonroyPetException {
		
		if (this.nombre.equals(nombre)) {
			throw new MonroyPetException("Error, el nuevo nobre debe ser distinto del anterior");
		}
		
		this.nombre = nombre;
	}
	
	public String toString () {
		
		if (tipo.equals("GATO")) {
			tipoComida = "Pescados";
		}
		else {
			tipoComida = "Huesos";
		}
		
		String info = "Nombre: " + nombre + "; Tipo: " + tipo + "; Puntos: " + puntos + "; " + tipoComida + " en el almacén: " + comida;
		return info;
	}
	
	public void darComida () throws MonroyPetException {
		
		if (this.comida==0) {
			throw new MonroyPetException("No queda comida en el almacén");
		}
		
		this.comida--;
	}
	
	public void comprarComida (int numeroComprar) throws MonroyPetException {
		
		if (numeroComprar*PRECIO_COMIDA>this.puntos) {
			throw new MonroyPetException("Cantidad de puntos insuficientes");
		}
		
		this.comida = comida+numeroComprar;
		this.puntos = puntos-(numeroComprar*PRECIO_COMIDA);
	}
	
	public void jugar (int minutosJugar) throws MonroyPetException, ControlParentalException {
		
		if (minutosJugar>MAX_MINUTOS_JUGAR) {
			throw new MonroyPetException("No se pueden jugar más de 20 minutos");
		}
		
		if (totalJugadoEntreTodasMascotas==TIEMPO_MAX_JUGAR) {
			throw new ControlParentalException("Las mascotas tienen sueño... Se van a dormir ZZZZ");
		}
		
		if (totalJugadoEntreTodasMascotas + minutosJugar>=TIEMPO_MAX_JUGAR) {
			this.puntos = puntos+(100-totalJugadoEntreTodasMascotas)*PUNTOS_POR_MINUTO_JUGADO;
			totalJugadoEntreTodasMascotas = TIEMPO_MAX_JUGAR;
		}
		else {
			this.puntos = puntos+(minutosJugar*PUNTOS_POR_MINUTO_JUGADO);
			totalJugadoEntreTodasMascotas = totalJugadoEntreTodasMascotas + minutosJugar;
		}
	}
}
