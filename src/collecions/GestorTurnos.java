/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package collecions;
import java.util.LinkedList;
/**
 *
 * @author almap
 */
public class GestorTurnos {
    
    public static void main(String[] args) {

        // Cree una LinkedList para guardar los turnos
        LinkedList<String> turnos = new LinkedList<>();

        // Agrege las personas a la fila inicial
        turnos.add("Ana");
        turnos.add("Luis");
        turnos.add("Marta");

        // Mostre la fila inicial
        System.out.println("Fila inicial: " + turnos);

        // Agrege a Carlos al final de la fila
        turnos.addLast("Carlos");

        // Agrege a Sofia al principio por tener turno prioritario
        turnos.addFirst("Sofia");

        // Mostre quien es la primera persona de la fila
        // getFirst obtiene el primer elemento sin eliminarlo
        System.out.println("Primera persona: " + turnos.getFirst());

        // Elimine a la primera persona porque ya fue atendida
        // removeFirst devuelve el elemento que se elimino
        String personaAtendida = turnos.removeFirst();

        // Mostreel nombre de la persona atendida
        System.out.println("Persona atendida: " + personaAtendida);

        // Mostre la fila despues de atender a la persona
        System.out.println("Fila actual: " + turnos);
    }
}