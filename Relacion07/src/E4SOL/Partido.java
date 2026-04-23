package E4SOL;

public class Partido {
	
	private int jornada;
	private Equipo equipoLocal;
	private Equipo equipoVisitante;
	private int golesLocal;
	private int golesVisitante;
	private char resultadoQuiniela;
	private boolean partidoJugado;
	private static final int JORNADA_INICIAL = 1;
	private static final int JORNADA_FINAL = 38;
	private static final int LIMITE_GOLES = 30;
	
	public Partido(int jornada, Equipo equipoLocal, Equipo equipoVisitante) throws PartidoException {
		this.jornada = jornada;
		this.equipoLocal = equipoLocal;
		this.equipoVisitante = equipoVisitante;
		
		if (equipoLocal.equals(equipoVisitante)) {
            throw new PartidoException("Error. Los equipos no pueden ser iguales.");
        }
        if (jornada<JORNADA_INICIAL || jornada>JORNADA_FINAL) {
            throw new PartidoException("Error. La jornada debe estar entre " + JORNADA_INICIAL + " y " + JORNADA_FINAL + ".");
        }

        this.jornada = jornada;
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
        this.partidoJugado = false; //El partido no ha sido jugado aún.
    }

	public int getJornada() {
		return jornada;
	}

	public Equipo getEquipoLocal() {
		return equipoLocal;
	}

	public Equipo getEquipoVisitante() {
		return equipoVisitante;
	}

	public int getGolesLocal() throws PartidoException {
		if (!partidoJugado) {
			throw new PartidoException("Error. El partido no ha sido jugado aún, y no hay información de los goles.");
		}
		
		return golesLocal;
	}

	public int getGolesVisitante() throws PartidoException {
		if (!partidoJugado) {
			throw new PartidoException("Error. El partido no ha sido jugado aún, y no hay información de los goles.");
		}
		
		return golesVisitante;
	}

	public char getResultadoQuiniela() throws PartidoException {
		if (!partidoJugado) {
			throw new PartidoException("Error. El partido no ha sido jugado aún, y no hay información de la quiniela.");
		}
		
		return resultadoQuiniela;
	}
	
	public boolean isPartidoJugado() {
		return partidoJugado;
	}

    public void ponerResultado(String resultado) throws PartidoException {
        if (partidoJugado) {
            throw new PartidoException("Error. El partido ya ha sido jugado");
        }

        String[] goles = resultado.split("-");
        if (goles.length!=2) {
            throw new PartidoException("Error. El resultado debe tener el formato 'X-Y'.");
        }

        golesLocal = Integer.parseInt(goles[0]);
        golesVisitante = Integer.parseInt(goles[1]);

        if (golesLocal<0 || golesLocal>LIMITE_GOLES || golesVisitante<0 || golesVisitante>LIMITE_GOLES) {
        	throw new PartidoException("Error. Los goles deben estar entre 0 y " + LIMITE_GOLES + ".");
        }

        //Establecemos el resultado de la quiniela.
        if (golesLocal>golesVisitante) {
            this.resultadoQuiniela = '1'; //Gana el local.
            equipoLocal.incrementarPartidosGanados();
        } else if (golesLocal<golesVisitante) {
            this.resultadoQuiniela = '2'; //Gana el visitante.
            equipoVisitante.incrementarPartidosGanados();
        } else {
            this.resultadoQuiniela = 'X'; //Empate.
        }

        this.partidoJugado = true; //El partido ha sido jugado.
    }

	public String toString() {
		String info;
		
		if (!partidoJugado) {
			info = "Partido entre " + equipoLocal.getNombreEquipo() + " y " + equipoVisitante.getNombreEquipo() + " todavía no se ha jugado";
		} else {
			info = "Partido entre " + equipoLocal.getNombreEquipo() + " y el equipo visitante " + equipoVisitante.getNombreEquipo() + " ha finalizado con " +
                    golesLocal + " goles de equipo local y " + golesVisitante + " goles de equipo visitante. Resultado quiniela = " + resultadoQuiniela;
		}
		
		return info;
	}
}