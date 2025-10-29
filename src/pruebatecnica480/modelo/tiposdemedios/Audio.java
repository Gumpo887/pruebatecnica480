package pruebatecnica480.modelo.tiposdemedios;

/**
 * Representa un tipo de dato multimedia de Audio.
 * <p>
 * Hereda de la clase abstracta {@link Data}, conteniendo una representación
 * en cadena de la información de audio (e.g., el nombre de una canción o pista).
 * </p>
 *
 * @author Jesus
 * @see Data
 */
public class Audio extends Data {

	/**
	 * Constructor para crear una instancia de {@code Audio}.
	 * <p>
	 * Inicializa el contenido de audio enviando la cadena de datos a la superclase {@link Data}.
	 * </p>
	 * @param data La cadena de caracteres que representa la información del audio (e.g., "Artista - Título").
	 */
	public Audio(String data) {
		super(data); // Recogemos los datos y los envíamos a la clase madre Data.
	}

	/**
	 * Obtiene la cadena de caracteres que representa la información de audio.
	 * <p>
	 * Este método accede directamente al campo {@code data} heredado de la superclase {@link Data}.
	 * </p>
	 * @return La cadena de datos de audio.
	 */
	public String getData() {
		return data;
	}

	/**
	 * Provee una representación en cadena de caracteres del objeto {@code Audio}.
	 *
	 * @return Una cadena que muestra el nombre de la clase y el dato que contiene.
	 */
	@Override
	public String toString() {
		return "Audio [data=" + data + "]";
	}
	
}
