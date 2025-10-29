# Prueba técnica 480

Resolución de la prueba técnica para 480.

## Diseño

Se ha creado una jerarquía de clases abstractas Disc -> MediaDisc (herencia) de las cuales heredarán las clases de los diferentes tipos de discos de medios como Hdd, BluRay, VinylDisc o Cd.

Se han implementado dos interfaces (segregación de interfaces) para implementar los métodos de escritura y lectura según toque al medio, puesto que algunos son escribibles y legibles, como Hdd, y otros únicamente legibles como VinylDisc.

Además se ha definido una clase base Data -> Video, Audio, Binary para englobar los distintos tipos de datos que podrán ser legibles y/o escribibles en los distintos medios. Además las interfaces reciben un tipo genérico para adaptar sus métodos al tipo de datos que manejarán (polimorfismo).

Se ha optado por este diseño por ser especialmente flexible y robusto, respetando la encapsulación y permitiendo definir de manera sencilla cada nuevo medio que se desee agregar teniendo en cuenta el tipo de datos que contendrá y si será de escritura o no.

Además se ha tenido en cuenta que algunos medios tienen características especiales, como VinylDisc que posee diferentes formatos como LP o SINGLE recogidos en un enum dentro de la propia clase para facilitar la legibilidad a la hora de instanciar. 

También se ha tenido en cuenta las particularidades de medios como Hdd que no tienen un tamaño fijo, ni una capacidad de almacenamiento fija ni una velocidad o tamaño fijos (se podría valorar el uso de otro enum ahí para seguir mejorando la legibilidad).

Se ha creado también una clase Application que representa el punto de entrada del programa y en el que se demuestra con sencillos mensajes en pantalla el correcto funcionamiento del código.

Por último se ha optado por una estructura en paquetes que facilite la comprensión del proyecto en general.

## Estructura

```
└───pruebatecnica480
    │   Application.java
 	 │
    ├───interfaces
    │       Readable.java
    │       Writable.java
    │
    └───modelo
        │   Disc.java
        │   Frisbee.java
        │
        ├───discosdemedios
        │       BluRay.java
        │       Cd.java
        │       Hdd.java
        │       MediaDisc.java
        │       VinylDisc.java
        │
        └───tiposdemedios
                Audio.java
                Binary.java
                Data.java
                Video.java
```
## Documentación
Todas las clases cuentan con extensiva documentación JavaDoc.

## Consideraciones futuras
Creación de una pequeña suite de tests unitarios con JUnit5 para verificar el correcto funcionamiento del modelo.