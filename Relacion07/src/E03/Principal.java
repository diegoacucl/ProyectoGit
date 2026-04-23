package E03;

import java.util.Scanner;

public class Principal {

/*
 * Crear una clase Jarra que utilizaremos para simular algunas de las acciones que podemos realizar
con una jarra. Cada jarra tiene una determinada capacidad (en litros). Además una jarra dispondrá de
una cantidad de agua que podrá ir variando a medida que realicemos operaciones con ellas. Las jarras
se crearán siempre vacías.

Las acciones que podremos realizar sobre una jarra son:
◦ Llenar la jarra por completo desde un grifo.
◦ Vaciarla por completo.
◦ Volcar el contenido de una jarra en otra.

Por ejemplo: Disponemos de dos jarras A y B de capacidades 7 y 4 litros respectivamente. Podemos llenar
la jarra A (no podemos echar menos del total de la jarra porque no sabríamos a ciencia cierta cuánta agua
tendría). Luego volcar A sobre B (no cabe todo por lo que en A quedan 3 litros y B está llena). Ahora vaciar B.
Después volver a volcar A sobre B. En esta situación, A está vacía y B tiene 3 litros.

Además se debe guardar en la clase Jarra el total de agua que se ha consumido llenando objetos Jarra.

Realizar un programa que cree dos jarras A y B (solicitando las capacidades por teclado) inicialmente
vacías. Después se realizará un menú que permita:

1. Llenar jarra: Se solicitará con la pregunta “¿Qué jarra desea llenar (A/B)?” y se llenará la jarra
correspondiente.
2. Vaciar jarra: Se realizará la pregunta “¿Qué jarra desea vaciar (A/ B)?” y se vaciará la jarra
correspondiente.
3. Volcar jarra A en B .
4. Volcar jarra B en A.
5. Ver estado de las jarras: Se mostrará la capacidad y el agua que contiene, tanto para la
jarra A como para la B.
6. Salir: Cuando salga debe mostrarse un mensaje que indique "El total de agua que se ha
gastado llenando jarras es XXX litros".
*/
	
	private static Scanner teclado=new Scanner(System.in);
	
	private static int aguaGastada = 0;
	
	public static void main(String[] args) {
			
		int opcion;
		
		try {
			System.out.print("Introduce la capacidad de la jarra A: ");
			int capacidadA = Integer.parseInt(teclado.nextLine());
		
			System.out.print("Introduce la capacidad de la jarra B: ");
			int capacidadB = Integer.parseInt(teclado.nextLine());
	
			Jarra jarraA = new Jarra(capacidadA);
			Jarra jarraB = new Jarra(capacidadB);
			
			do {
				opcion = mostrarMenu();
				tratarMenu(opcion, jarraA, jarraB);
			} while (opcion!=6);

		} catch (JarraException e) {
			System.out.println(e.getMessage());
		}
	}
	
	private static int mostrarMenu () {
		
		int opcion;
		
		System.out.println("\n" + "MENÚ");
		System.out.println("1. Llenar jarra");
		System.out.println("2. Vaciar jarra");
		System.out.println("3. Volcar jarra A en B");
		System.out.println("4. Volcar jarra B en A");
		System.out.println("5. Ver estado de las jarras");
		System.out.println("6. Salir");
		System.out.print("\n" + "Elige una opción: ");
		
		opcion = Integer.parseInt(teclado.nextLine());
		return opcion;
	}
	
	private static void tratarMenu (int opcion, Jarra jarraA, Jarra jarraB) {
		
		char jarraLlenar, jarraVaciar;
		
		try {
			switch (opcion) {
				case 1: {
					do {
						System.out.println("¿Qué jarra desea llenar (A/B)?");
						jarraLlenar = teclado.nextLine().charAt(0);
					} while (jarraLlenar!='A' && jarraLlenar!='B');
				
					if (jarraLlenar=='A') {
						jarraA.llenarJarra();
						aguaGastada = aguaGastada+jarraA.getCapacidad();
					}
					else {
						jarraB.llenarJarra();
						aguaGastada = aguaGastada+jarraB.getCapacidad();
					}
					break;
				}
				case 2: {
					do {
						System.out.println("¿Qué jarra desea vaciar (A/B)?");
						jarraVaciar = teclado.nextLine().charAt(0);
					} while (jarraVaciar!='A' && jarraVaciar!='B');
					
					if (jarraVaciar=='A') {
						jarraA.vaciarJarra();
					}
					else {
						jarraB.vaciarJarra();
					}
					break;
				}
				case 3: {
					jarraA.volcarJarra(jarraB);
					break;	
				}
				case 4: {
					jarraB.volcarJarra(jarraA);	
					break;
				}
				case 5: {
					System.out.println("Jarra A: " + jarraA.toString());
					System.out.println("Jarra B: " + jarraB.toString());
					break;
				}
				case 6 : {
					System.out.println("El total de agua que se ha gastado llenando jarras es " + aguaGastada + "litros");
					break;
				}
			}
		}
		catch (JarraException e) {
			System.out.println(e.getMessage());
		}
	}
}
