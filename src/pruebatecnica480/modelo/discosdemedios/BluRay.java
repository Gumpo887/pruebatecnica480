package pruebatecnica480.modelo.discosdemedios;

import pruebatecnica480.modelo.tiposdemedios.Video;
import pruebatecnica480.interfaces.Readable;

/**
 * Representa un disco óptico Blu-ray.
 * <p>
 * Un Blu-ray es un tipo específico de {@link MediaDisc} diseñado para almacenar
 * contenido de alta definición, típicamente de tipo {@link Video}. Implementa la
 * interfaz {@link Readable} para permitir la recuperación del video almacenado.
 * </p>
 *
 * @author Jesus
 * @see MediaDisc
 * @see Readable
 */
public class BluRay extends MediaDisc<Video> implements Readable<Video> {

	/** Nombre descriptivo del medio: "Blu Ray Disc". */
	public static final String MEDIA_NAME = "Blu Ray Disc";
	
	/** Tipo de tecnología de almacenamiento: "Optic device". */
	public static final String MEDIUM_TYPE = "Optic device";
	
	/** Capacidad de almacenamiento estándar: "25GB". */
	public static final String STORAGE_SIZE = "25GB";
	
	/** Radio físico estándar del disco: 5.0 (unidad de medida definida por la superclase). */
	public static final double RADIUS = 5;
	
	/** Revoluciones por minuto (RPM) típicas de lectura: 50. */
	public static final int RPM = 50;
	
	/**
	 * Constructor para crear un objeto {@code BluRay}.
	 * <p>
	 * Llama al constructor de la superclase {@link MediaDisc} e inicializa el
	 * tipo de información que contendrá el disco con el objeto {@code Video} proporcionado.
	 * </p>
	 *
	 * @param informationStored La instancia de {@link Video} que se almacenará en el Blu-ray.
	 */
	public BluRay(Video informationStored) {
		super(RADIUS, RPM, MEDIA_NAME, STORAGE_SIZE, MEDIUM_TYPE);
		setInformationStored(informationStored);
	}

	/**
	 * Implementación del método de lectura de la interfaz {@link Readable}.
	 * Simula la lectura del disco Blu-ray e imprime un mensaje en consola.
	 *
	 * @return La instancia de {@link Video} que está almacenada en el disco.
	 */
	@Override
	public Video read() {
		System.out.println("Reading blu ray...");
		return getInformationStored();
	}

	/**
	 * Genera una representación en cadena de caracteres de la instancia de Blu-ray.
	 * Incluye información detallada del medio, tamaño, tipo y el contenido almacenado.
	 *
	 * @return Una cadena que describe el estado y las propiedades del objeto Blu-ray.
	 */
	@Override
	public String toString() {
		return "BluRay [getMediaName()=" + getMediaName() + ", getStorageSize()=" + getStorageSize()
				+ ", getMediumType()=" + getMediumType() + ", getInformationStored()=" + getInformationStored()
				+ ", getRadius()=" + getRadius() + ", getRpm()=" + getRpm() + "]";
	}
	
}
