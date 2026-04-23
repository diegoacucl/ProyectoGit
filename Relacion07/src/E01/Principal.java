package E01;

import java.util.Scanner;

public class Principal {

/*
 * Define una clase Linea con dos atributos: puntoA y puntoB. Son los dos puntos por los que pasa la
línea en un espacio de dos dimensiones. La clase dispondrá de los siguientes métodos:
◦ Linea(Punto, Punto): Constructor que recibe como parámetros dos objetos de la clase
Punto, que son utilizados para inicializar los atributos. Debe comprobarse que no son el mismo
punto.
◦ gets y sets.
◦ Debe redefinir el método equals para comparar líneas.
◦ moverDerecha(double): Desplaza la línea a la derecha la distancia que se indique.
◦ moverIzquierda(double): Desplaza la línea a la izquierda la distancia que se indique.
◦ moverArriba(double): Desplaza la línea hacia arriba la distancia que se indique.
◦ moverAbajo(double): Desplaza la línea hacia abajo la distancia que se indique.
◦ Método que nos permita mostrar la información de la línea de la siguiente forma:
[puntoA,puntoB]. Por ejemplo: [(0.0,0.0),(1.0,1.0)].

Realiza un programa que inicialmente cree una línea solicitando los datos por teclado. Después debe
mostrar un menú con las siguientes opciones:
1. Mover línea: Solicitará el movimiento (A-arriba, B-ABajo, I-Izquierda, D-Derecha) y realice el
movimiento
2. Mostrar línea
3. Salir
*/
	
	private static Scanner teclado=new Scanner(System.in);
	
	public static void main(String[] args) {
		
		Punto puntoA, puntoB;
		Linea linea;
		int opcion;
		
		try {
			puntoA = crearPunto("Primer punto: ");
			puntoB = crearPunto("Segundo punto: ");
			linea = crearLinea(puntoA, puntoB);
			
			do {
				opcion = mostrarMenu();
				tratarMenu(opcion, linea);
			} while (opcion!=3);
		} 
		catch (LineaException e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	public static Punto crearPunto (String msg) {
		
		double x, y;
		Punto punto;
		
		System.out.println(msg);
		
		System.out.print("Introduzca la coordenada x del punto: ");
		x = Double.parseDouble(teclado.nextLine());
		
		System.out.print("Introduzca la coordenada y del punto: ");
		y = Double.parseDouble(teclado.nextLine());
		
		punto = new Punto(x, y);
		
		return punto;
	}
	
	public static Linea crearLinea (Punto puntoA, Punto puntoB) throws LineaException {
		
		Linea linea = new Linea(puntoA, puntoB);

		return linea;
	}
	
	public static int mostrarMenu () {
		
		int opcion;
		
		do {
			System.out.println("\n" + "MENÚ");
			System.out.println("1. Mover línea");
			System.out.println("2. Mostrar línea");
			System.out.println("3. Salir");
			opcion = Integer.parseInt(teclado.nextLine());
		} while (opcion<1 || opcion>3);
		
		return opcion;
	}
	
	public static void tratarMenu (int opcion, Linea linea) {
		
		char direccion;
		double distanciaMover;
		
		try {
			switch (opcion) {
				case 1: {
					do {
						System.out.print("Elija la dirección del movimiento (A-arriba, B-ABajo, I-Izquierda, D-Derecha): ");
						direccion = teclado.nextLine().charAt(0);
					} while (direccion!='A' && direccion!='B' && direccion!='I' && direccion!='D');
					
					System.out.print("Introduzca la distancia a la quiere mover la línea: ");
					distanciaMover = Double.parseDouble(teclado.nextLine());
					
					switch (direccion) {
						case 'A': {
							linea.moverArriba(distanciaMover);
							break;
						}
						case 'B': {
							linea.moverAbajo(distanciaMover);
							break;
						}
						case 'I': {
							linea.moverIzquierda(distanciaMover);
							break;
						}
						case 'D': {
							linea.moverDerecha(distanciaMover);
							break;
						}
					}
					break;
				}
				case 2: {
					System.out.println(linea.toString());
					break;
				}
			}
		} 
		catch(LineaException e) {
			System.out.println(e.getMessage());
		}
		
	}
}
