package E01;

public class Punto {

	private double x;
	private double y;
	
	public Punto (double x, double y) {
		setX(x);
		setY(y);
	}
	
	public double getX () {
		return this.x;
	}
	
	public double getY () {
		return this.y;
	}
	
	public void setX (double x) {
		this.x = x;
	}
	
	public void setY (double y) {
		this.y = y;
	}
	
	public String toString () {
		String info = "Punto: x=" + this.x + "; y=" + this.y;
		return info;
	}
}
