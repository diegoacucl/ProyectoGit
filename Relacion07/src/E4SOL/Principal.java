package E4SOL;

public class Principal {

	public static void main(String[] args) {
        Equipo equipo1 = new Equipo("Real Betis Balompié", "Benito Villamarín", "Sevilla");
        Equipo equipo2 = new Equipo("Sevilla FC", "Sánchez Pizjuan", "Sevilla");
        Equipo equipo3 = new Equipo("Real Madrid", "Santiago Bernabeu", "Madrid");

        Partido partido1 = null;
        Partido partido2 = null;
        Partido partido3 = null;

        //Intentamos crear los tres partidos con el resultado correspondiente.
        try {
            partido1 = new Partido(1, equipo1, equipo2);
            partido1.ponerResultado("2-1"); //Intentamos con el primer resultado.

            partido2 = new Partido(2, equipo1, equipo3);
            partido2.ponerResultado("0-0"); //Intentamos con el segundo resultado.
        
            partido3 = new Partido(3, equipo2, equipo3);
            partido3.ponerResultado("1-2"); //Intentamos con el tercer resultado.
        } catch (PartidoException error) {
            System.out.println(error.getMessage());
        }

        //Mostramos la información de los partidos (aunque se podría poner también partido.toString()).
        if (partido1!=null) {
            System.out.println(partido1);
        }
        if (partido2!=null) {
            System.out.println(partido2);
        }
        if (partido3!=null) {
            System.out.println(partido3);
        }
        
        //Mostramos la información de los equipos (aunque se podría poner también equipo.toString()).
        System.out.println(equipo1);
        System.out.println(equipo2);
        System.out.println(equipo3);
    }
}