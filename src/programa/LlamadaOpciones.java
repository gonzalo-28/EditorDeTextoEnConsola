
package programa;

import programa.opciones.Cargar;
import programa.opciones.Crear;
import programa.opciones.Duplicar;
import programa.opciones.Eliminar;
import tdalista.ListaDobleEnlazada;
import tdalista.Texto;

public class LlamadaOpciones {
    public static void main(int opcion, ListaDobleEnlazada lista) {
        if(opcion == 1) {
            Crear.main(lista);
            
        }
        else if (opcion == 2) {
            Cargar.main(lista, opcion);
            
        }
        else if (opcion == 3) {
            Eliminar.main(lista, opcion);
            
        }
        else if (opcion == 4) {
            Duplicar.main(lista, opcion);
        }
        else {
            System.out.println("See u later.");
        }
    }
}
