package pruebatecnica480.interfaces;

import pruebatecnica480.modelo.tiposdemedios.Data;

/**
 * Define la capacidad de un medio o dispositivo para recibir y almacenar datos.
 * <p>
 * Esta interfaz es utilizada por todos los dispositivos que pueden guardar
 * información, aceptando un objeto del tipo de dato genérico especificado.
 * </p>
 *
 * @param <T> El tipo de dato que puede ser escrito en el recurso. {@code T} debe ser
 * un subtipo de {@link Data} (por ejemplo, {@code Audio}, {@code Video}, {@code Binary}).
 */
public interface Writable<T extends Data> {

	/**
	 * Escribe o guarda un dato específico en el medio de almacenamiento.
	 *
	 * @param data El objeto de tipo genérico {@code T} que contiene la información
	 * a ser almacenada en el medio (e.g., una pista de audio, un archivo binario).
	 */
	void write(T data);
	
}