package E02REP;

import java.util.Objects;

public class Fracción {

	private int numerador;
	private int denominador;
	
	public Fracción (int numerador, int denominador) throws FracciónException {
		setNumerador(numerador);
		setDenominador(denominador);
	}
	
	public int getNumerador () {
		return numerador;
	}
	
	public int getDenominador () {
		return denominador;
	}
	
	public void setNumerador (int numerador) {
		this.numerador = numerador;
	}
	
	public void setDenominador (int denominador) throws FracciónException {
		
		if (denominador==0) {
			throw new FracciónException("Error, el denominador no puede ser 0");
		}
		
		this.denominador = denominador;
	}
	
	public String toString () {
		String info = "Fracción: " + numerador + "/" + denominador;
		return info;
	}
	
	public int hashCode () {
		return Objects.hash(denominador, numerador);
	}

	public boolean equals (Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Fracción other = (Fracción) obj;
		return denominador == other.denominador && numerador == other.numerador;
	}

	public Fracción sumar (Fracción fraccion) throws FracciónException {
		
		int numerador = this.numerador*fraccion.denominador + fraccion.numerador*this.denominador;
		int denominador = this.denominador*fraccion.denominador;
		
		Fracción resultado = new Fracción(numerador, denominador);
		return resultado;
	}
	
	public Fracción restar (Fracción fraccion) throws FracciónException {
		
		int numerador = this.numerador*fraccion.denominador - fraccion.numerador*this.denominador;
		int denominador = this.denominador*fraccion.denominador;
		
		Fracción resultado = new Fracción(numerador, denominador);
		return resultado;
	}
	
	public Fracción multiplicar (Fracción fraccion) throws FracciónException {
		
		int numerador = this.numerador*fraccion.numerador;
		int denominador = this.denominador*fraccion.denominador;
		
		Fracción resultado = new Fracción(numerador, denominador);
		return resultado;
	}
	
	public Fracción division (Fracción fraccion) throws FracciónException {
		
		int numerador = this.numerador*fraccion.denominador;
		int denominador = this.denominador*fraccion.numerador;
		
		Fracción resultado = new Fracción(numerador, denominador);
		return resultado;
	}	
}
