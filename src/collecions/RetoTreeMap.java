/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package collecions;
import java.util.TreeMap;

/**
 *
 * @author almap
 */
public class RetoTreeMap {
    
    public static void main(String[] args) {

        // Creae un TreeMap para guardar las frutas
        // String sera la clave y Integer sera el valor
        TreeMap<String, Integer> frutas = new TreeMap<>();

        // Agrege cinco frutas en desorden
        // Pera tiene un valor null
        frutas.put("Uva", 20);
        frutas.put("Kiwi", 15);
        frutas.put("Pera", null);
        frutas.put("Fresa", 10);
        frutas.put("Mango", 30);

        // Mostre las frutas ordenadas automaticamente por su clave
        System.out.println("Frutas ordenadas: " + frutas);

        // Actualize el valor de Mango
        frutas.put("Mango", 25);

        // Elimine la fruta que tiene el valor null
        frutas.remove("Pera");

        // Mostre el mapa despues de realizar los cambios
        System.out.println("Mapa actualizado: " + frutas);

        // Mostre la primera clave del TreeMap
        System.out.println("Primera fruta: " + frutas.firstKey());

        // Mostre la ultima clave del TreeMap
        System.out.println("Ultima fruta: " + frutas.lastKey());

        // Mostre el rango desde Fresa hasta Pera
        // subMap incluye Fresa pero no incluye Pera
        System.out.println("Rango de frutas: " + frutas.subMap("Fresa", "Pera"));

        // Mostre la clave anterior a Kiwi
        System.out.println("Clave anterior a Kiwi: " + frutas.lowerKey("Kiwi"));

        // Mostre la clave siguiente a Kiwi
        System.out.println("Clave siguiente a Kiwi: " + frutas.higherKey("Kiwi"));
    }
}
