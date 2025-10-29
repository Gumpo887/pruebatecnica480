package pruebatecnica480.modelo.tiposdemedios;

/**
 * Clase base abstracta para todos los tipos de datos o contenidos multimedia.
 * <p>
 * Sirve como el tipo fundamental para la información que puede ser almacenada en
 * un {@link pruebatecnica480.modelo.discosdemedios.MediaDisc}. Las clases hijas
 * (como {@link Video}, {@link Audio}, o {@link Binary}) representan los tipos
 * de datos concretos.
 * </p>
 *
 * @author Jesus
 */
public abstract class Data {
	
	/**
	 * La representación en cadena de caracteres del dato o contenido.
	 * <p>
	 * Este campo es {@code protected} para permitir el acceso directo en las clases
	 * hijas (subtipos de Data) y {@code final} para asegurar que el contenido
	 * no cambie una vez inicializado.
	 * </p>
	 */
	protected final String data;

	/**
	 * Constructor para la clase base {@code Data}.
	 * <p>
	 * Es llamado por los constructores de las clases hijas para inicializar el contenido
	 * del dato.
	 * </p>
	 *
	 * @param data La cadena de caracteres que representa el contenido del dato (e.g., el nombre de un archivo).
	 */
	public Data(String data) {
		super();
		this.data = data;
	}

}
