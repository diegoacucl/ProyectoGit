package E01;

public class Linea {

	private Punto puntoA;
	private Punto puntoB;
	
	//Cambio proyecto Git

	public Linea (Punto puntoA, Punto puntoB) throws LineaException {
		setPuntoA(puntoA);
		setPuntoB(puntoB);
	}
	
	public Punto getPuntoA () {
		return puntoA;
	}
	
	public Punto getPuntoB () {
		return puntoB;
	}
	
	public void setPuntoA (Punto puntoA) throws LineaException {
		if (puntoA.equals(this.puntoB)==true) {
			throw new LineaException("Error, no se puede crear la línea. Son el mismo punto");
		}
		this.puntoA = puntoA;
	}
	
	public void setPuntoB (Punto puntoB) throws LineaException {
		if (puntoB.equals(this.puntoA)==true) {
			throw new LineaException("Error, no se puede crear la línea. Son el mismo punto");
		}
		this.puntoB = puntoB;
	}
	
	public String toString () {
		String info = "Linea: [" + this.puntoA + ", " + this.puntoB + "]";
		return info;
	}
	
	public void moverDerecha (double distanciaMover) throws LineaException {
		if (distanciaMover<=0) {
			throw new LineaException("Error, no se puede mover la linea esa distancia");
		}
		
		puntoA.setX(puntoA.getX() + distanciaMover);
		puntoB.setX(puntoB.getX() + distanciaMover);
	}
	
	public void moverIzquierda (double distanciaMover) throws LineaException {
		if (distanciaMover<=0) {
			throw new LineaException("Error, no se puede mover la linea esa distancia");
		}
		
		puntoA.setX(puntoA.getX() - distanciaMover);
		puntoB.setX(puntoB.getX() - distanciaMover);
	}
	
	public void moverArriba (double distanciaMover) throws LineaException {
		if (distanciaMover<=0) {
			throw new LineaException("Error, no se puede mover la linea esa distancia");
		}
		
		puntoA.setY(puntoA.getY() + distanciaMover);
		puntoB.setY(puntoB.getY() + distanciaMover);
	}
	
	public void moverAbajo (double distanciaMover) throws LineaException {
		if (distanciaMover<=0) {
			throw new LineaException("Error, no se puede mover la linea esa distancia");
		}
		
		puntoA.setY(puntoA.getY() - distanciaMover);
		puntoB.setY(puntoB.getY() - distanciaMover);
	}
} 
