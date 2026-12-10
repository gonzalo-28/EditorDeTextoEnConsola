
package programa.opciones;

import java.time.ZonedDateTime;
import tda.Pila;
import tda.metodosPila;
import tdalista.ListaDobleEnlazada;
import tdalista.Texto;

public class Duplicar {
    public static void main(ListaDobleEnlazada lista, int opcion) {
        if(lista.estaVacia()) {
            System.out.println("No hay ningun texto para duplicar.\n");
        } else {
            int i = Mostrar.main(lista, opcion);

            if(i==0) {
                return;
            }
            
            Texto txt = lista.iesimo(i);
            
            //Copiar pila
            Pila<String> pilaCopia = metodosPila.copiar(txt.getGuardado());
            
            //Creacion del texto copia
            Texto txtCopia = new Texto(txt.getNombre() + "(1)", ZonedDateTime.now().toString(), ZonedDateTime.now().toString(), pilaCopia);
            
            //Añadir la copia en la lista
            lista.agregar(txtCopia);
            
        }
        
    }
}
