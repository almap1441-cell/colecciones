/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package collecions;
import java.util.LinkedHashSet;

/**
 *
 * @author almap
 */
public class PaginasVisitadas {
    
    public static void main(String[] args) {

        // Cree un LinkedHashSet para guardar las paginas
        LinkedHashSet<String> paginas = new LinkedHashSet<>();

        // Agrege las paginas visitadas
        paginas.add("Google");
        paginas.add("YouTube");
        paginas.add("Facebook");
        paginas.add("Google");
        paginas.add("Instagram");

        // Mostre las paginas en el orden en que fueron agregadas
        // LinkedHashSet conserva el orden y elimina los repetidos
        System.out.println("Paginas visitadas:");
        System.out.println(paginas);

        // Mostre la cantidad de paginas diferentes
        System.out.println("Cantidad de paginas: " + paginas.size());

        // Comprobe si YouTube se encuentra registrado
        System.out.println("Se visito YouTube: " + paginas.contains("YouTube"));
    }
}
    