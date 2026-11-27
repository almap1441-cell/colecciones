/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package collecions;
import java.util.HashSet;
/**
 *
 * @author almap
 */
public class LimpiarEtiquetas {
    
    public static void main(String[] args) {

        // Cree un HashSet para guardar las etiquetas
        // String indica que vamos a guardar datos de texto
        HashSet<String> etiquetas = new HashSet<>();

        // Agrege las etiquetas al conjunto
        etiquetas.add("playa");
        etiquetas.add("sol");
        etiquetas.add("playa");
        etiquetas.add("verano");
        etiquetas.add("sol");

        // Mostre las etiquetas guardadas
        // HashSet elimina automaticamente los elementos repetidos
        System.out.println("Etiquetas registradas:");
        System.out.println(etiquetas);

        // Mostre la cantidad de etiquetas diferentes
        System.out.println("Cantidad de etiquetas: " + etiquetas.size());

        // Comprobe si existe la etiqueta verano
        // contains devuelve true si encuentra el elemento
        System.out.println("Incluyo verano: " + etiquetas.contains("verano"));
    }
}
    
