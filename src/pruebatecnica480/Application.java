
package pruebatecnica480;

import pruebatecnica480.modelo.Frisbee;
import pruebatecnica480.modelo.discosdemedios.*;
import pruebatecnica480.modelo.discosdemedios.VinylDisc.VinylType;
import pruebatecnica480.modelo.tiposdemedios.*;

/**
 * Clase principal de la aplicación.
 * <p>
 * Contiene el método {@code main} que sirve como punto de entrada
 * para la ejecución del programa, demostrando la creación y uso de
 * diferentes tipos de medios de almacenamiento (CD, HDD, Vinyl, BluRay)
 * y un objeto no relacionado (Frisbee) para ejemplificar la funcionalidad.
 * </p>
 *
 * @author Jesus
 * @version 1.0
 * @since 2023-10-29
 */
public class Application {

    /**
     * Método principal (punto de entrada) de la aplicación.
     * <p>
     * Se encarga de instanciar y probar los métodos de varios objetos
     * que representan diferentes tipos de discos o medios giratorios.
     * </p>
     *
     * @param args Argumentos de la línea de comandos (no utilizados en este caso).
     */
    public static void main(String[] args) {

        // Crea un CD de audio y prueba los métodos
        System.out.println("Prueba de CD de Audio");
        Audio pistaDeAudio = new Audio("ACDC - Stiff Upper Lip");
        Cd<Audio> unCdAudio = new Cd<Audio>(pistaDeAudio);
        unCdAudio.spin();
        System.out.println(unCdAudio.read());
        System.out.println(unCdAudio.toString());
        System.out.println("\n");
        
        // Crea un HDD y prueba los métodos
        System.out.println("Prueba de Disco Duro (HDD)");
        Hdd miDiscoDuro = new Hdd("1TB", 5, 10000);
        Binary unPrograma = new Binary("Buscaminas");
        miDiscoDuro.spin();
        miDiscoDuro.write(unPrograma);
        System.out.println(miDiscoDuro.read());
        System.out.println(miDiscoDuro.toString());
        System.out.println("\n");
        
        // Crea un vinilo y prueba los métodos
        System.out.println("Prueba de Vinilo (LP)");
        VinylDisc miVinilo = new VinylDisc(pistaDeAudio, VinylType.LP);
        miVinilo.spin();
        System.out.println(miVinilo.read());
        System.out.println(miVinilo.toString());
        System.out.println("\n");

        // Crea un bluray y prueba los métodos
        System.out.println("Prueba de BluRay");
        Video unVideo = new Video("Predator");
        BluRay miBluRay = new BluRay(unVideo);
        miBluRay.spin();
        System.out.println(miBluRay.read());
        System.out.println(miBluRay.toString());
        System.out.println("\n");

        // Crea un frisbee
        System.out.println("El Frisbee");
        Frisbee unFrisbee = new Frisbee();
        unFrisbee.spin();
    }

}