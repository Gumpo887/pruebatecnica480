package pruebatecnica480.modelo.discosdemedios;

import pruebatecnica480.interfaces.Readable;
import pruebatecnica480.modelo.tiposdemedios.Data;

/**
 * Clase genérica que representa un Compact Disc (CD) de solo lectura.
 * <p>
 * Este disco óptico es capaz de almacenar cualquier tipo de dato que extienda
 * de {@link Data}. Hereda de {@link MediaDisc} e implementa la interfaz {@link Readable}
 * para permitir la recuperación de la información almacenada.
 * </p>
 *
 * @param <T> La clase de datos genérica que se almacenará y leerá del CD.
 * Debe ser un subtipo de {@link Data} (e.g., Audio, Video, Binary).
 * @author Jesus
 * @see MediaDisc
 * @see Readable
 */
public class Cd<T extends Data> extends MediaDisc<T> implements Readable<T> { 
	// Con <T extends Data> nos aseguramos que solo se puedan instanciar Cd de subtipos de Data.
	
	/** Nombre comercial estándar del medio: "Compact Disc". */
	public static final String MEDIA_NAME = "Compact Disc";
	
	/** Tipo de tecnología de almacenamiento: "Optic device". */
	public static final String TYPE = "Optic device";
	
	/** Capacidad típica de almacenamiento de un CD: "750mb". */
	public static final String STORAGE_SIZE = "750mb";
	
	/** Radio físico estándar del disco: 5.0 (unidades coherentes con el proyecto). */
	public static final double RADIUS = 5;
	
	/** Revoluciones por minuto (RPM) típicas para lectura: 50. */
	public static final int RPM = 50;

	/**
	 * Constructor para crear un objeto {@code Cd}.
	 * <p>
	 * Los parámetros de inicialización del disco (radio, RPM, nombre, tamaño, tipo)
	 * se toman de las constantes estáticas de esta clase y se pasan directamente
	 * al constructor de la superclase {@link MediaDisc}.
	 * </p>
	 *
	 * @param informationStored La información de tipo genérico {@code T} que será almacenada en el CD.
	 */
	public Cd(T informationStored) {
		super(RADIUS, RPM, MEDIA_NAME, STORAGE_SIZE, TYPE);
		setInformationStored(informationStored);
	}

	/**
	 * Implementa el método de lectura de la interfaz {@link Readable}.
	 * Simula la lectura del CD e imprime un mensaje en consola.
	 *
	 * @return La instancia de datos de tipo genérico {@code T} almacenada en el disco.
	 */
	@Override
	public T read() {
		System.out.println("Reading cd...");
		return getInformationStored();
	}
	
	/**
	 * Genera una representación en cadena de caracteres de la instancia de CD.
	 *
	 * @return Una cadena que describe las propiedades del CD y el contenido genérico almacenado.
	 */
	@Override
	public String toString() {
		return "Cd [sgetMediaName()=" + getMediaName() + ", getStorageSize()=" + getStorageSize()
				+ ", getMediumType()=" + getMediumType() + ", getInformationStored()=" + getInformationStored()
				+ ", getRadius()=" + getRadius() + ", getRpm()=" + getRpm() + "]";
	}
	
}