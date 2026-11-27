/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package collecions;
import java.util.HashMap;
/**
 *
 * @author almap
 */
public class InventarioPerfumeria {
    
    public static void main(String[] args) {

        // Cree un HashMap para guardar los perfumes
        // Integer sera la clave y String sera el nombre del perfume
        HashMap<Integer, String> perfumes = new HashMap<>();

        // Agreges cinco perfumes con sus respectivos codigos
        perfumes.put(101, "Dior");
        perfumes.put(102, "Versace");
        perfumes.put(103, "Hawas");
        perfumes.put(104, "Azzaro");
        perfumes.put(105, "Boss");

        // Mostre todos los perfumes registrados
        System.out.println("Inventario de perfumes:");
        System.out.println(perfumes);

        // Buscaque un perfume utilizando su codigo
        // get obtiene el valor relacionado con la clave indicada
        System.out.println("Perfume con codigo 102: " + perfumes.get(102));

        // Modifique el nombre del perfume con codigo 103
        // put actualiza el valor cuando la clave ya existe
        perfumes.put(103, "Hawas Black");

        // Mostre el inventario despues de modificar el perfume
        System.out.println("Inventario modificado:");
        System.out.println(perfumes);

        // Elimine el perfume con codigo 105
        perfumes.remove(105);

        // Mostre el inventario despues de eliminar el perfume
        System.out.println("Inventario final:");
        System.out.println(perfumes);

        // Mostre la cantidad de perfumes registrados
        System.out.println("Cantidad de perfumes: " + perfumes.size());
    }
}
