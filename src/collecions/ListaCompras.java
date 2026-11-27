/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package collecions;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author almap
 */
public class ListaCompras {
    
    public static void main(String[] args) {

        // Cree una lista de tipo String utilizando ArrayList
        List<String> compras = new ArrayList<>();

        // Agrege cinco productos a la lista
        compras.add("Leche");
        compras.add("Pan");
        compras.add("Huevos");
        compras.add("Arroz");
        compras.add("Jabon");

        // Mostre la lista completa
        System.out.println("Lista de compras:");
        System.out.println(compras);

        // Elimine el producto Pan de la lista
        compras.remove("Pan");

        // Modifique el primer producto de la lista
        compras.set(0, "Leche deslactosada");

        // Modifique otro producto de la lista
        compras.set(2, "Frijoles");

        // Mostre la lista despues de realizar los cambios
        System.out.println("Lista modificada:");
        System.out.println(compras);

        // Utilize size para conocer la cantidad de productos
        System.out.println("Cantidad de productos: " + compras.size());
    }
}
    