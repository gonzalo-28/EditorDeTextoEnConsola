
package programa.opciones;

import java.util.Scanner;
import tda.Pila;
import tdalista.Texto;
import java.time.ZonedDateTime;
import programa.Redaccion;
import tdalista.ListaDobleEnlazada;

public class Crear {
    public static void main(ListaDobleEnlazada lista) {
        //Solicitud de nombre
        System.out.println("Nombre del nuevo texto: ");
        Scanner sc = new Scanner(System.in);
        String nombre = sc.nextLine();
        
        //Creacion del texto
        Pila<String> content = new Pila();
        content.apilar("");
        Texto txt = new Texto(nombre, ZonedDateTime.now().toString(), ZonedDateTime.now().toString(), content);
        
        //Agregar el txt a la lista de Textos existentes
        lista.agregar(txt);
        
        //Llamar a la parte de Redacción
        Redaccion.main(txt);

    }
}
