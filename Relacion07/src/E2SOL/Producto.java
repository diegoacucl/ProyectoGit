package E2SOL;

import java.util.Objects;

public class Producto {
	private static final int MAXIMO_PORCENTAJE = 100;
	private static int contadorCodigo = 0;  //Atributo de la clase que sirve como contador para generar un código único.
    private int codigo;
    private String descripcion;
    private double precioSinIva;
    private Categoria categoria;

    public Producto(String descripcion, double precioSinIva, Categoria categoria) {
        setPrecioSinIva(precioSinIva);
        this.descripcion = descripcion;
        this.precioSinIva = precioSinIva;
        this.categoria = categoria;
        contadorCodigo++;
    	this.codigo = contadorCodigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecioSinIva() {
        return precioSinIva;
    }
    
    public Categoria getCategoria() {
        return categoria;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public void setPrecioSinIva(double precioSinIva) {
        this.precioSinIva = precioSinIva;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public double calcularPrecioVenta() {
    	double precioVenta = this.precioSinIva+(this.precioSinIva*categoria.getIva()/MAXIMO_PORCENTAJE);
        return precioVenta;
    }

	@Override
	public String toString() {
		return "Producto: " + getDescripcion() + ", código: " + getCodigo() + "precio sin IVA: " + precioSinIva + ", precio con IVA: " + calcularPrecioVenta() + ", categoría: " + categoria.getNombre();
	}

	@Override
	public int hashCode() {
		return Objects.hash(categoria, codigo, descripcion, precioSinIva);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Producto other = (Producto) obj;
		return Objects.equals(categoria, other.categoria) && codigo == other.codigo
				&& Objects.equals(descripcion, other.descripcion)
				&& Double.doubleToLongBits(precioSinIva) == Double.doubleToLongBits(other.precioSinIva);
	}
}