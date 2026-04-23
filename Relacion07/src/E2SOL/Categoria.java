package E2SOL;

import java.util.Objects;

public class Categoria {
	private static final int MAXIMO_IVA = 30;
	private static final int MINIMO_IVA = 0;
	private String nombre;
    private double iva;

    public Categoria(String nombre, double iva) throws SupermercadoException {
        this.nombre = nombre;
        setIva(iva);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getIva() {
        return iva;
    }

    public void setIva(double iva) throws SupermercadoException {
    	if (iva<MINIMO_IVA || iva>MAXIMO_IVA) {
    		throw new SupermercadoException("Error. El IVA no es correcto.");
    	}
    		
        this.iva = iva;
    }

	@Override
	public String toString() {
		return "Categoria [nombre=" + nombre + ", iva=" + iva + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Categoria other = (Categoria) obj;
		return Objects.equals(nombre, other.nombre);
	}
}