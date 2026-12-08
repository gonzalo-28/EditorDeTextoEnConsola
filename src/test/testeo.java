
package test;

import java.util.Scanner;
import programa.LlamadaOpciones;
import programa.Menu;
import tdalista.ListaDobleEnlazada;

import tdalista.Texto;

public class testeo {
    
    public static void main(String[] args) {
        int opcion = 0;
        int cantidadOpciones = 5;
        ListaDobleEnlazada lista = new ListaDobleEnlazada();
        
        
        while(opcion != cantidadOpciones ) {
            //Llamada al menu principal
            Menu.main();
        
            //Leer opcion
            Scanner sc = new Scanner(System.in);
            opcion = sc.nextInt();
        
            //Solo una opcion disponible
            while(opcion<1 || opcion> cantidadOpciones) {
                System.err.println("Error. Solo se puede escoger una opcion entre el 1 y " + cantidadOpciones 
                        +  ". "); System.out.println("");
                System.out.print("Escoja de nuevo una opcion: ");
                opcion = sc.nextInt();

            }
            
            System.out.println("");
            LlamadaOpciones.main(opcion, lista);
        }
    }
}
