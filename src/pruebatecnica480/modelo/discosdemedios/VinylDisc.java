package pruebatecnica480.modelo.discosdemedios;

import pruebatecnica480.interfaces.Readable;
import pruebatecnica480.modelo.tiposdemedios.Audio;

/**
 * Representa un disco de vinilo (Long Play o Single) como un medio de almacenamiento analógico.
 * <p>
 * Hereda de {@link MediaDisc} y está especializado para almacenar datos de tipo {@link Audio}.
 * Es un medio de solo lectura, por lo que implementa la interfaz {@link Readable}.
 * <p>
 * Utiliza el {@code enum} anidado {@link VinylType} para definir las especificaciones
 * físicas (radio, RPM y capacidad) del disco.
 * </p>
 *
 * @author Jesus
 * @see MediaDisc
 * @see Readable
 */
public class VinylDisc extends MediaDisc<Audio> implements Readable<Audio> {

	/** Nombre descriptivo general del medio: "Vinyl Disc". */
	public static final String MEDIA_NAME = "Vinyl Disc";
	
	/** Tipo de tecnología de almacenamiento: "Analogic device". */
	public static final String MEDIUM_TYPE = "Analogic device";
	
	/**
	 * Enumeración de apoyo que define los tipos predefinidos de discos de vinilo.
	 * <p>
	 * Cada constante de la enumeración lleva asociados los atributos físicos y
	 * de capacidad necesarios para construir un objeto {@code LP} específico.
	 * </p>
	 */
	public enum VinylType {
		/** Vinilo de larga duración (Long Play). */
		LP(30, 33, "LP", "60min"),
		
		/** Vinilo sencillo (Single). */
		SINGLE(25, 78, "Single", "25min");
		
		private final double radius;
		private final int rpm;
		private final String vinilTypeName;
		private final String storageSize;
		
		/**
		 * Constructor privado para las constantes del {@code enum} {@code VinylType}.
		 *
		 * @param radius El radio del vinilo.
		 * @param rpm Las revoluciones por minuto para la reproducción.
		 * @param vinilTypeName El nombre descriptivo del tipo de vinilo (e.g., "LP").
		 * @param storageSize La capacidad de tiempo de reproducción del vinilo (e.g., "60min").
		 */
		private VinylType(double radius, int rpm, String vinilTypeName, String storageSize) {
			this.radius = radius;
			this.rpm = rpm;
			this.vinilTypeName = vinilTypeName;
			this.storageSize = storageSize;
		}

		/**
		 * Obtiene el radio físico asociado a este tipo de vinilo.
		 * @return El radio.
		 */
		public double getRadius() {
			return radius;
		}

		/**
		 * Obtiene las RPM asociadas a este tipo de vinilo.
		 * @return Las revoluciones por minuto.
		 */
		public int getRpm() {
			return rpm;
		}

		/**
		 * Obtiene el nombre descriptivo del tipo de vinilo.
		 * @return El nombre del tipo de vinilo (LP o Single).
		 */
		public String getVinilTypeName() {
			return vinilTypeName;
		}

		/**
		 * Obtiene el tamaño o capacidad de almacenamiento asociado a este tipo de vinilo.
		 * @return La capacidad de tiempo de reproducción.
		 */
		public String getStorageSize() {
			return storageSize;
		}
	}
	
	/**
	 * Constructor para instanciar un objeto {@code LP} (disco de vinilo).
	 * <p>
	 * Los parámetros físicos y de capacidad del vinilo (radio, RPM, tamaño)
	 * se extraen del objeto {@code vinylType} proporcionado al constructor de la superclase {@link MediaDisc}.
	 * </p>
	 *
	 * @param informationStored La información de tipo {@link Audio} que se grabará en el vinilo.
	 * @param vinylType El tipo de vinilo ({@link VinylType#LP} o {@link VinylType#SINGLE}) que define sus propiedades físicas.
	 */
	public VinylDisc(Audio informationStored, VinylType vinylType) {
		super(vinylType.getRadius(), vinylType.getRpm(), MEDIA_NAME, vinylType.getStorageSize(), MEDIUM_TYPE);
		setInformationStored(informationStored);
	}

	/**
	 * Implementación del método de lectura de la interfaz {@link Readable}.
	 * Simula la lectura (reproducción) del vinilo.
	 *
	 * @return La instancia de {@link Audio} que está grabada en el vinilo.
	 */
	@Override
	public Audio read() {
		System.out.println("Reading the vinyl...");
		return getInformationStored();
	}

	/**
	 * Genera una representación en cadena de caracteres de la instancia de Vinyl Disc.
	 *
	 * @return Una cadena que describe las propiedades físicas del vinilo y el contenido de audio almacenado.
	 */
	@Override
	public String toString() {
		return "VinylDisc [getMediaName()=" + getMediaName() + ", getStorageSize()=" + getStorageSize()
				+ ", getMediumType()=" + getMediumType() + ", getInformationStored()=" + getInformationStored()
				+ ", getRadius()=" + getRadius() + ", getRpm()=" + getRpm() + "]";
	}

}
