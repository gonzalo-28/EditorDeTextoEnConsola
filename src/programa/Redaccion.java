
package programa;

import java.util.Scanner;
import tda.Pila;
import tda.metodosPila;
import tdalista.Texto;

public class Redaccion {
    public static void carga(String cima) {
        // Cargar el avance del txt
        System.out.println("Redacta: "); System.out.println("");
        System.out.print(cima);
        
    }
    
    public static void main(Texto txt) {
        // Obtener el texto más último
        String cima = metodosPila.cima(txt.getGuardado());
        
        carga(cima);
        
        //Continuar el nuevo guardado
        Scanner sc = new Scanner(System.in);
        String seguido = sc.nextLine();
        
        //Retroceder
        boolean backORup = seguido.equals("-b") || seguido.equals("-u");
        if(backORup) {
            Pila<String> pila2 = new Pila();
            
            while(backORup) {
                if(seguido.equals("-b")) {
                    if(!metodosPila.only(txt.getGuardado())) {
                        pila2.apilar(txt.getGuardado().desapilar());
                        cima = metodosPila.cima(txt.getGuardado());
                    } else {
                        System.out.println("No se puede retroceder.\n");
                    }

                    
                } else {
                    if(!pila2.estaVacia()) {
                        cima = pila2.desapilar();
                        txt.getGuardado().apilar(cima);
                    } else {
                        System.out.println("No se puede recuperar mas.\n");
                    }
                    
                }
                
                carga(cima);
                seguido = sc.nextLine();
                
                //actualización de la condición de comandos
                backORup = seguido.equals("-b") || seguido.equals("-u");
            }
            
            //Vaciar la segunda pila
            while(!pila2.estaVacia()) {
                txt.getGuardado().apilar(pila2.desapilar());
                
            }
        }
        
        //Enter para obtener un nuevo guardado
        if(!seguido.equals("")) {
            String nuevo = cima + seguido;
            txt.getGuardado().apilar(nuevo);
        } 

    }
}
