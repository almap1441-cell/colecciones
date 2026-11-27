/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package collecions;
import java.util.*;
/**
 *
 * @author almap
 */
public class OrdenarNumeros {
    
    public static void main(String[] args) {

        // Creamos una lista de numeros enteros utilizando ArrayList
        List<Integer> numeros = new ArrayList<>();

        // Agrege los numeros de la lista inicial
        numeros.add(12);
        numeros.add(4);
        numeros.add(9);
        numeros.add(2);
        numeros.add(15);
        numeros.add(6);

        // Mostre la lista antes de ordenarla
        System.out.println("Lista original: " + numeros);

        // Utilize Collections.sort para ordenar de menor a mayor
        Collections.sort(numeros);

        // Mostre la lista despues de ordenarla
        System.out.println("Lista ordenada: " + numeros);
    }
}