
package programa.opciones;

import java.util.Scanner;
import programa.Redaccion;
import tdalista.ListaDobleEnlazada;

public class Cargar {
    public static void main(ListaDobleEnlazada lista, int opcion) {
        if(lista.estaVacia()) {
            System.out.println("No hay textos guardados. \n");
            
        } else {
            int i = Mostrar.main(lista, opcion);

            if(i==0) {
                return;
            }
        
            Redaccion.main(lista.iesimo(i));
        }
    }
}
