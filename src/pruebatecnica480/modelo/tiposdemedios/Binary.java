package pruebatecnica480.modelo.tiposdemedios;

/**
 * Representa un tipo de dato binario o de archivo genérico.
 * <p>
 * Hereda de la clase abstracta {@link Data}, conteniendo una representación
 * en cadena del archivo binario (e.g., el nombre de un programa o documento).
 * </p>
 *
 * @author Jesus
 * @see Data
 */
public class Binary extends Data {

	/**
	 * Constructor para crear una instancia de {@code Binary}.
	 * <p>
	 * Inicializa el contenido binario enviando la cadena de datos a la superclase {@link Data}.
	 * </p>
	 * @param data La cadena de caracteres que representa el archivo binario (e.g., "Buscaminas.exe").
	 */
	public Binary(String data) {
		super(data); // Recogemos los datos y los envíamos a la clase madre Data.
	}
	
	/**
	 * Obtiene la cadena de caracteres que representa la información del archivo binario.
	 * <p>
	 * Este método accede directamente al campo {@code data} heredado de la superclase {@link Data}.
	 * </p>
	 * @return La cadena de datos binarios.
	 */
	public String getData() {
		return this.data;
	}
	
	/**
	 * Provee una representación en cadena de caracteres del objeto {@code Binary}.
	 *
	 * @return Una cadena que muestra el nombre de la clase y el dato que contiene.
	 */
	@Override
	public String toString() {
		return "Binary [data=" + data + "]";
	}
	
}