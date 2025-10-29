package pruebatecnica480.modelo.discosdemedios;

import pruebatecnica480.interfaces.Readable;
import pruebatecnica480.interfaces.Writable;
import pruebatecnica480.modelo.tiposdemedios.Data;

/**
 * Representa una Unidad de Disco Duro (Hard Disk Drive, HDD) magnético.
 * <p>
 * Un HDD es un dispositivo de almacenamiento polivalente que puede almacenar
 * cualquier tipo de contenido que herede de la clase abstracta {@link Data}.
 * Hereda de {@link MediaDisc} con el tipo base {@code Data} y, al ser un
 * dispositivo tanto de lectura como de escritura, implementa las interfaces
 * {@link Readable} y {@link Writable}.
 * </p>
 *
 * @author Jesus
 * @see MediaDisc
 * @see Readable
 * @see Writable
 */
public class Hdd extends MediaDisc<Data> implements Readable<Data>, Writable<Data> {

	/** Nombre descriptivo del medio: "Hard Disk Drive". */
	public static final String MEDIA_NAME = "Hard Disk Drive";
	
	/** Tipo de tecnología de almacenamiento: "Magnetic device". */
	public static final String MEDIA_TYPE = "Magnetic device";
	
	/**
	 * Constructor para crear un objeto {@code Hdd}.
	 * <p>
	 * Este constructor inicializa el radio, las RPM y el tamaño de almacenamiento,
	 * ya que estos valores varían entre los discos duros. La información almacenada
	 * ({@code informationStored}) se asume vacía y se establecerá más tarde
	 * mediante el método {@link #write(Data) write()}.
	 * </p>
	 *
	 * @param storageSize La capacidad de almacenamiento del disco (e.g., "1TB", "500GB").
	 * @param radius El radio físico del disco (e.g., 2.5 o 3.5 pulgadas).
	 * @param rpm Las revoluciones por minuto a las que gira el disco (e.g., 5400, 7200, 10000).
	 */
	public Hdd(String storageSize, double radius, int rpm) {
		super(radius, rpm, MEDIA_NAME, storageSize, MEDIA_TYPE);
	}

	/**
	 * Implementación del método de escritura de la interfaz {@link Writable}.
	 * Almacena el dato proporcionado en el atributo {@code informationStored}.
	 *
	 * @param data El objeto de tipo {@link Data} a ser escrito en el disco duro.
	 */
	@Override
	public void write(Data data) {
		System.out.println("Writing hdd...");
		setInformationStored(data);
	}

	/**
	 * Implementación del método de lectura de la interfaz {@link Readable}.
	 * Simula la lectura del disco e imprime un mensaje en consola.
	 *
	 * @return La instancia de {@link Data} que está almacenada en el disco.
	 */
	@Override
	public Data read() {
		System.out.println("Reading hdd...");
		return getInformationStored();
	}

	/**
	 * Genera una representación en cadena de caracteres de la instancia de HDD.
	 *
	 * @return Una cadena que describe las propiedades físicas del HDD y el contenido almacenado.
	 */
	@Override
	public String toString() {
		return "Hdd [getMediaName()=" + getMediaName() + ", getStorageSize()=" + getStorageSize() + ", getMediumType()="
				+ getMediumType() + ", getInformationStored()=" + getInformationStored() + ", getRadius()="
				+ getRadius() + ", getRpm()=" + getRpm() + "]";
	}
	
}