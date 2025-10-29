package pruebatecnica480.modelo.discosdemedios;

import pruebatecnica480.modelo.Disc;


/**
 * Clase base abstracta genérica que representa un disco diseñado para almacenar medios.
 * <p>
 * Hereda de la clase abstracta {@link Disc} y añade propiedades específicas
 * del medio de almacenamiento, como el nombre, el tipo de tecnología y el tamaño.
 * No debe ser instanciada directamente.
 * </p>
 *
 * @param <T> El tipo de dato genérico que puede ser almacenado en el disco.
 * {@code T} debe ser una clase hija de {@link pruebatecnica480.modelo.tiposdemedios.Data}.
 * @author Jesus
 * @see Disc
 */
public abstract class MediaDisc<T> extends Disc {
	
	/**
	 * El nombre comercial o descriptivo del medio (e.g., "Compact Disc", "Hard Disk Drive").
	 * Este campo es final y se inicializa en el constructor.
	 */
	private final String mediaName; 
	
	/**
	 * El tipo de tecnología del medio (e.g., "Optic device", "Magnetic device", "Analogic device").
	 * Este campo es final y se inicializa en el constructor.
	 */
	private final String mediumType; 
	
	/**
	 * La capacidad de almacenamiento del disco (e.g., "750mb", "1TB").
	 * Este campo es final y se inicializa en el constructor.
	 */
	private final String storageSize; 
	
	/**
	 * El contenido de datos genérico almacenado en el disco.
	 * Es de acceso protegido para forzar el uso de los métodos {@code read()} y {@code write()}
	 * definidos en las interfaces {@code Readable} y {@code Writable} por las clases hijas.
	 */
	private T informationStored;
	
	/**
	 * Constructor de la clase abstracta {@code MediaDisc}.
	 * <p>
	 * Inicializa los campos de esta clase (nombre, tamaño y tipo de medio)
	 * y llama al constructor de la superclase {@link Disc} para inicializar
	 * el radio y las RPM.
	 * </p>
	 * * @param radius El radio del disco.
	 * @param rpm Las revoluciones a las que gira el disco.
	 * @param mediaName El nombre del disco de medios.
	 * @param storageSize El tamaño de almacenamiento del disco de medios.
	 * @param mediumType El tipo de medio (óptico, magnético, analógico, etc).
	 */
	public MediaDisc(double radius, int rpm, String mediaName, String storageSize, String mediumType) {
		super(radius, rpm);
		this.mediaName = mediaName;
		this.storageSize = storageSize;
		this.mediumType = mediumType;
	}

	/**
	 * Obtiene el nombre del disco de medios.
	 * * @return El nombre del medio.
	 */
	public String getMediaName() {
		return mediaName;
	}

	/**
	 * Obtiene el tamaño de almacenamiento del disco.
	 * * @return El tamaño de almacenamiento.
	 */
	public String getStorageSize() {
		return storageSize;
	}

	/**
	 * Obtiene el tipo de tecnología del medio.
	 * * @return El tipo de medio (óptico, magnético, etc.).
	 */
	public String getMediumType() {
		return mediumType;
	}
	
	/**
	 * Obtiene la información genérica almacenada en el disco.
	 * Este método es protegido y su uso está destinado a las clases que implementan {@code Readable}.
	 * * @return El objeto de tipo genérico {@code T} almacenado.
	 */
	protected T getInformationStored() {
	    return informationStored;
	}

	/**
	 * Establece la información genérica en el disco.
	 * Este método es protegido y su uso está destinado a las clases que implementan {@code Writable}.
	 * * @param data El objeto de tipo genérico {@code T} a almacenar.
	 */
	protected void setInformationStored(T data) {
	    this.informationStored = data;
	}

}