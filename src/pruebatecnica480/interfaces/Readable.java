package pruebatecnica480.interfaces;

import pruebatecnica480.modelo.tiposdemedios.Data;

/**
 * Define la capacidad de un medio o dispositivo para leer datos.
 * <p>
 * Esta interfaz es utilizada por todos los dispositivos que pueden recuperar
 * información almacenada, devolviendo un objeto del tipo de dato genérico especificado.
 * </p>
 *
 * @param <T> El tipo de dato que puede ser leído del recurso. {@code T} debe ser
 * un subtipo de {@link Data} (por ejemplo, {@code Audio}, {@code Video}, {@code Binary}).
 */
public interface Readable<T extends Data> {
	
	/**
	 * Realiza la operación de lectura de un dato desde el medio.
	 *
	 * @return Una instancia del tipo genérico {@code T}, que representa el dato leído
	 * (e.g., una canción, un video, o un archivo binario).
	 */
	T read();

}