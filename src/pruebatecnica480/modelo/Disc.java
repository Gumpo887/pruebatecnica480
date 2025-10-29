package pruebatecnica480.modelo;

/**
 * Clase base abstracta que representa cualquier tipo de disco físico que gira.
 * <p>
 * Sirve como ancestro común para todos los tipos de discos, ya sean de
 * almacenamiento de datos (como CD, HDD) o no (como un Frisbee).
 * Implementa la funcionalidad básica de girar.
 * </p>
 * * @author Jesus
 * @version 1.0
 * @since 2023-10-29
 */
public abstract class Disc {
	
	/**
	 * El radio del disco en una unidad de medida consistente (e.g., centímetros o pulgadas).
	 * Este valor es final y se establece al construirse el objeto.
	 */
	private final double radius;
	
	/**
	 * Revoluciones por minuto (RPM) a las que gira el disco.
	 * Este valor es final y se establece al construirse el objeto.
	 */
	private final int rpm;
	
	/**
	 * Constructor para la clase base {@code Disc}.
	 * Inicializa el radio y las revoluciones por minuto del disco.
	 * * @param radius El radio del disco.
	 * @param rpm Las revoluciones por minuto a las que gira el disco.
	 */
	public Disc(double radius, int rpm) {
		super();
		this.radius = radius;
		this.rpm = rpm;
	}

	/**
	 * Simula la acción de girar del disco.
	 * Muestra por consola las RPM a las que está girando el disco.
	 */
	public void spin() {
		System.out.println("The disc is spinning at " + this.rpm);
	}

	/**
	 * Obtiene el radio del disco.
	 * * @return El radio del disco.
	 */
	public double getRadius() {
		return radius;
	}
	
	/**
	 * Obtiene las revoluciones por minuto (RPM) del disco.
	 * * @return Las revoluciones por minuto del disco.
	 */
	public int getRpm() {
		return rpm;
	}

	/**
	 * Provee una representación en cadena de caracteres del objeto {@code Disc}.
	 * Incluye el radio, las RPM y el resultado del método {@code getRadius()} con fines de depuración.
	 * * @return Una cadena de caracteres que representa las propiedades del disco.
	 */
	@Override
	public String toString() {
		return "Disc [radius=" + radius + ", rpm=" + rpm + ", getRadius()=" + getRadius() + "]";
	}
	
}