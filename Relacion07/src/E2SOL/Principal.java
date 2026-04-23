package E2SOL;

public class Principal {

	public static void main(String[] args) {
		//Creamos las categorías y productos.
		try {
        	Categoria categoriaElectronica = new Categoria("Electrónica", 1);
			Categoria categoriaAlimentacion = new Categoria("Alimentación", 2);
			
			Producto producto1 = new Producto("Tablet", 370, categoriaElectronica);
			Producto producto2 = new Producto("Pan", 1.3, categoriaAlimentacion);

			//Mostramos los detalles de los productos.
			System.out.println("Producto: " + producto1.getDescripcion());
			System.out.println("Código: " + producto1.getCodigo());
			System.out.println("Precio sin IVA: " + producto1.getPrecioSinIva());
			System.out.println("Precio de venta (con IVA): " + producto1.calcularPrecioVenta());
			System.out.println();

			System.out.println("Producto: " + producto2.getDescripcion());
			System.out.println("Código: " + producto2.getCodigo());
			System.out.println("Precio sin IVA: " + producto2.getPrecioSinIva());
			System.out.println("Precio de venta (con IVA): " + producto2.calcularPrecioVenta());
		} catch (SupermercadoException error) {
			System.out.println(error.getMessage());
		}
    }
}