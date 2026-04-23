package E01REP;

import java.util.Scanner;

public class Principal {

	private static final Scanner teclado = new Scanner(System.in);
	
	public static void main(String[] args) {

		int opcion;
		
		try {
			MonroyPet mascota1 = new MonroyPet("Nombre1", "PERRO");
			MonroyPet mascota2 = new MonroyPet("Nombre2", "GATO");
			
			do {
				opcion = mostrarMenu();
				tratarMenu(opcion, mascota1, mascota2);
			} while (opcion!=5);
			
		} catch (MonroyPetException e) {
			System.out.println(e.getMessage());
		}
		catch (ControlParentalException e) {
			System.out.println(e.getMessage());
		}
	}
	
	public static int mostrarMenu () {
		
		int opcion;
		
		System.out.println("\n" + "----- MENÚ ----- ");
		System.out.println("1. DAR COMIDA");
		System.out.println("2. COMPRAR COMIDA");
		System.out.println("3. JUGAR");
		System.out.println("4. INFORMACIÓN DE LA MASCOTA");
		System.out.println("5. SALIR" + "\n");
		
		do {
			opcion=Integer.parseInt(teclado.nextLine());
		} while (opcion<1 || opcion>5);
	
		return opcion;
	}
	
	public static void tratarMenu (int opcion, MonroyPet mascota1, MonroyPet mascota2) throws ControlParentalException {
		
		int numeroMascota, cantidadComida, cantidadTiempo;
		
		try {
			switch (opcion) {
				case 1: {
					do {
						System.out.print("¿A qué mascota le quieres dar de comer (1/2)? ");
						numeroMascota=Integer.parseInt(teclado.nextLine());
					} while (numeroMascota!=1 && numeroMascota!=2);
					
					if (numeroMascota==1) {
						mascota1.darComida();
					}
					else {
						mascota2.darComida();
					}
					
					break;
				}
				case 2: {
					do {
						System.out.print("¿A qué mascota le quieres comprar comida (1/2)? ");
						numeroMascota=Integer.parseInt(teclado.nextLine());
					} while (numeroMascota!=1 && numeroMascota!=2);
					
					System.out.print("Elije la cantidad de comida que quieres comprar: ");
					cantidadComida=Integer.parseInt(teclado.nextLine());
					
					if (numeroMascota==1) {
						mascota1.comprarComida(cantidadComida);
					}
					else {
						mascota2.comprarComida(cantidadComida);
					}
					
					break;
				}
				case 3: {
					do {
						System.out.print("¿Con qué mascota quieres jugar (1/2)? ");
						numeroMascota=Integer.parseInt(teclado.nextLine());
					} while (numeroMascota!=1 && numeroMascota!=2);
					
					System.out.print("Elije la cantidad de minutos que quieres jugar: ");
					cantidadTiempo=Integer.parseInt(teclado.nextLine());
					
					if (numeroMascota==1) {
						mascota1.jugar(cantidadTiempo);
					}
					else {
						mascota2.jugar(cantidadTiempo);
					}
										
					break;
				}
				case 4: {
					do {
						System.out.print("Elije la mascota (1/2): ");
						numeroMascota=Integer.parseInt(teclado.nextLine());
					} while (numeroMascota!=1 && numeroMascota!=2);
					
					if (numeroMascota==1) {
						System.out.println(mascota1.toString());
					}
					else {
						System.out.println(mascota2.toString());
					}
					
					break;
				}
			}
		} 
		catch (MonroyPetException e) {
			System.out.println(e.getMessage());;
		}
	}
}
