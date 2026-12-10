
package programa.opciones;

import java.util.Scanner;
import tdalista.ListaDobleEnlazada;


public class Mostrar {
    
    public static int main(ListaDobleEnlazada lista, int opcion) {
        System.out.println("");
        System.out.println("Textos guardados: "); System.out.println("");
        
        lista.mostrar();
        
        System.out.println("");
        System.out.print("Escoge el numero del texto a " + opcion(opcion) + " (0 para cancelar): ");
        
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();

        if(i==0) {
            System.out.println("No se escogio ningun texto. \n");
            return 0;
        }

        int max = lista.longitud();
        
        while(i>max) {
            System.err.println("Error!!! Solo escoger de los textos existentes.");
            System.out.print("Intente de nuevo, escoga el numero del texto a " + opcion(opcion) + ": ");
            i = sc.nextInt();
            
        }
        
        return i;
        
    }
    
    private static String opcion(int opcion) {
        if(opcion == 2) {
            return "cargar";
        } else if(opcion == 3) {
            return "eliminar";
        } else {
            return "duplicar";
        }
        
    }
}
