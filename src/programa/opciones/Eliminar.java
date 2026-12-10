
package programa.opciones;

import tdalista.ListaDobleEnlazada;

public class Eliminar {
    public static void main(ListaDobleEnlazada lista, int opcion) {
        if(lista.estaVacia()) {
            System.out.println("No hay textos guardados. \n");
            
        } else {
            int i = Mostrar.main(lista, opcion);

            if(i==0) {
                return;
            }
        
            lista.eliminar(i);
        }
        
    }
}
