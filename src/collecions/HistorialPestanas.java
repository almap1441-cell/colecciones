/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package collecions;
import java.util.LinkedHashMap;
import java.util.Map;
/**
 *
 * @author almap
 */
public class HistorialPestanas {
       public static void main(String[] args) {

        // Cree un LinkedHashMap para guardar las pestañas
        // Integer sera el ID y String sera el titulo de cada pagina
        Map<Integer, String> pestanas = new LinkedHashMap<>();

        // Agrege las tres pestañas iniciales
        pestanas.put(1, "Inicio");
        pestanas.put(2, "Noticias");
        pestanas.put(3, "Correo");

        // Mostre las pestañas registradas
        System.out.println("Pestanas iniciales:");
        System.out.println(pestanas);

        // Actualize el titulo de la pestaña 1
        // put modifica el valor sin cambiar su posicion
        pestanas.put(1, "Panel Principal");

        // Elimine la pestaña con ID 2
        pestanas.remove(2);

        // Mostre las pestañas que siguen abiertas
        System.out.println("Pestanas restantes:");

        // Recorri el mapa para mostrar cada pestaña
        for (Map.Entry<Integer, String> p : pestanas.entrySet()) {

            // Mostramos el ID y el titulo de cada pestaña
            System.out.println("Pestana " + p.getKey() + ": " + p.getValue());
        }
    }
}
