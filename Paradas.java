
package com.mycompany.viaje;

/**
 *
 * @author KRIST
 */
public class Paradas {
    Nodo primero;
    Nodo ultimo;
    
    public Paradas(){
        primero = null;
        ultimo = null;
    }
    
    public void agregar(String Nombre){
        Nodo nuevo = new Nodo(Nombre);
        if (primero == null){
            primero = nuevo;
            ultimo = nuevo;
            primero.Siguiente = primero;
            primero.anterior = ultimo;
        }else{
            ultimo.Siguiente = nuevo;
            nuevo.anterior = ultimo;
            nuevo.Siguiente = primero;
            primero.anterior = nuevo;
            ultimo = nuevo;
        }
    }
    
    public void mostrarRuta(){
        if (primero == null){
            System.out.println("No hay rutas");
            return;
        } 
        Nodo actual = primero;
        do {
            System.out.print(actual.Nombre + " -> ");
            actual = actual.Siguiente;
        } while (actual != primero);
        System.out.println("fusa");
        
    }
    
    public void Insertar(String parada, String nuevaParada){
        Nodo actual = primero;
        do{
           if (actual.Nombre.equalsIgnoreCase(parada)){
              Nodo nuevo = new Nodo(nuevaParada); 
              nuevo.Siguiente = actual.Siguiente;
              nuevo.anterior = actual;
              actual.Siguiente = nuevo;
              if (actual == ultimo)
                  ultimo = nuevo;
              return;
              
           } actual = actual.Siguiente; 

        }  while (actual != primero);
           System.out.println("Parada no encontrada" + parada);
            }
    
    public void Eliminar(String parada){
        if(primero == null) return;
        Nodo actual = primero;
        do{
            if(actual.Nombre.equalsIgnoreCase(parada)){
                if (actual == primero && actual == ultimo){
                    primero = ultimo = null;
                }else{
                    actual.anterior.Siguiente= actual.Siguiente;
                    actual.Siguiente.anterior= actual.anterior;
                    if (actual == primero) primero = actual.Siguiente;
                    if (actual == ultimo) ultimo = actual.anterior;
                }
                return;
            }
            actual = actual.Siguiente;
        }while (actual != primero);
        System.out.println("No se encontro la parada " + parada);
    }
    
    public void recorrido(String inicio, String destino){
        System.out.println("recorrido de ida:");
        Nodo actual = primero;
        while(!actual.Nombre.equalsIgnoreCase(inicio)){
            actual = actual.Siguiente;
        }
        do{
            System.out.print(actual.Nombre + " -> ");
            actual = actual.Siguiente;
        }while (!actual.Nombre.equalsIgnoreCase(destino));
        System.out.println(destino + " (llegada)");
        System.out.println("recorrido de regreso");
        do{
            System.out.print(actual.Nombre  + " <- ");
            actual = actual.anterior;
        } while(!actual.Nombre.equalsIgnoreCase(inicio));
        System.out.println(inicio + " regreso");
    }
    }
    

