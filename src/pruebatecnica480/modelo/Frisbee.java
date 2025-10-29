package pruebatecnica480.modelo;

/**
 * Representa un objeto Frisbee, un tipo de disco que, a diferencia de los medios
 * de almacenamiento, no tiene capacidades de lectura o escritura, pero sí la capacidad de girar.
 * <p>
 * Hereda la funcionalidad de girar ({@code spin()}) de la clase {@link Disc}.
 * </p>
 *
 * @author Jesus
 * @see Disc
 */
public class Frisbee extends Disc {

	/**
	 * Constructor por defecto para {@code Frisbee}.
	 * <p>
	 * Inicializa las propiedades del Frisbee llamando al constructor de la superclase
	 * {@link Disc} con valores fijos:
	 * <ul>
	 * <li>Radio (radius): 33 (simulando un tamaño)</li>
	 * <li>RPM (rpm): 200 (simulando una velocidad de giro)</li>
	 * </ul>
	
	 */
	public Frisbee() {
		// Llama al constructor de Disc(radius, rpm)
		super(33, 200);
	}

}