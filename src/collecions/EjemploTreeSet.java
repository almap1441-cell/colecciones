package Collecions;

import java.util.TreeSet;

public class EjemploTreeSet {

    public static void main(String[] args) {

        /*
         * EJERCICIO PROPUESTO
         *
         * Problema: Organizar las calificaciones de un grupo
         *
         * Un profesor registra las calificaciones de sus alumnos
         * pero algunos alumnos tienen la misma calificacion
         *
         * Las calificaciones son:
         * 90, 75, 85, 90, 100, 75, 95
         *
         * Objetivo:
         * Guardar las calificaciones en un TreeSet para eliminar
         * las repetidas y organizarlas automaticamente de menor a mayor
         *
         * Actividades:
         * 1. Crear un TreeSet de tipo Integer
         * 2. Agregar todas las calificaciones
         * 3. Mostrar las calificaciones ordenadas
         * 4. Eliminar la calificacion 85
         * 5. Mostrar el resultado final
         */

        // 1. Creamos el TreeSet
        TreeSet<Integer> calificaciones = new TreeSet<>();

        // 2. Agregamos las calificaciones
        calificaciones.add(90);
        calificaciones.add(75);
        calificaciones.add(85);
        calificaciones.add(90);
        calificaciones.add(100);
        calificaciones.add(75);
        calificaciones.add(95);

        // 3. Mostramos las calificaciones ordenadas
        System.out.println("Calificaciones ordenadas:");
        System.out.println(calificaciones);

        // 4. Eliminamos la calificacion 85
        calificaciones.remove(85);

        // 5. Mostramos el resultado final
        System.out.println("Resultado final:");
        System.out.println(calificaciones);

    }
}
