
package com.mycompany.viaje;

/**
 *
 * @author KRIST
 */
public class Viaje {

    public static void main(String[] args) {
      Paradas ruta = new Paradas(); 
      ruta.agregar("fusa");
      ruta.agregar("silvania");      
      ruta.agregar("tibacuy");
      ruta.agregar("pasca");
      ruta.agregar("arbelaez");
      System.out.println("Ruta de ida");
      ruta.mostrarRuta();
      
      ruta.Insertar("tibacuy", "san bernardo");
      System.out.println("nueva ruta entre silvania y tibacuy");
      ruta.mostrarRuta();
      
      ruta.Eliminar("arbelaez");
      System.out.println("ruta luego de eliminar arbelaez");
      ruta.mostrarRuta();
      
      System.out.println();
      
      ruta.recorrido("fusa", "pasca");
    }
}
