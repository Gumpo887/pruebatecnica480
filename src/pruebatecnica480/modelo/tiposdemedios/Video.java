package pruebatecnica480.modelo.tiposdemedios;

/**
 * Representa un tipo de dato multimedia de Video.
 * <p>
 * Hereda de la clase abstracta {@link Data}, conteniendo una representación
 * en cadena de la información del video (e.g., el título de una película o clip).
 * </p>
 *
 * @author Jesus
 * @see Data
 */
public class Video extends Data {

	/**
	 * Constructor para crear una instancia de {@code Video}.
	 * <p>
	 * Inicializa el contenido de video enviando la cadena de datos a la superclase {@link Data}.
	 * </p>
	 * @param data La cadena de caracteres que representa la información del video (e.g., "Título de la película").
	 */
	public Video(String data) {
		super(data); // Recogemos los datos y los envíamos a la clase madre Data.
	}

	/**
	 * Obtiene la cadena de caracteres que representa la información del video.
	 * <p>
	 * Este método accede directamente al campo {@code data} heredado de la superclase {@link Data}.
	 * </p>
	 * @return La cadena de datos de video.
	 */
	public String getData() {
		return data;
	}

	/**
	 * Provee una representación en cadena de caracteres del objeto {@code Video}.
	 *
	 * @return Una cadena que muestra el nombre de la clase y el dato que contiene.
	 */
	@Override
	public String toString() {
		return "Video [data=" + data + "]";
	}

}