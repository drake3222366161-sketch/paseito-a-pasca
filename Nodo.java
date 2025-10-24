
package com.mycompany.viaje;

/**
 *
 * @author KRIST
 */
public class Nodo {
    String Nombre;
    Nodo Siguiente;
    Nodo anterior;
    
    public Nodo(String Nombre){
        this.Nombre= Nombre;
        this.Siguiente = null;
        this.anterior = null;
    }
}
