
package tda;


public class metodosPila {
    
    public static Pila<String> copiar(Pila<String> pila) {
        Pila<String> copia = new Pila();
        Pila<String> aux = new Pila();
        
        while(!pila.estaVacia()) {
            aux.apilar(pila.desapilar());
        }
        
        while(!aux.estaVacia()) {
            String item = aux.desapilar();
            pila.apilar(item);
            copia.apilar(item);
        }
        
        return copia;
        
    }
    
    public static String cima(Pila<String> pila) {
        String cima = pila.desapilar();
        pila.apilar(cima);
        
        return cima;
        
    }
    
    // Te devuelve un valor booleano acerca de su la pila tiene un único elemento o no
    public static boolean only(Pila<String> pila) {
        if(pila.estaVacia()) return false;
        else {
            Pila<String> pila2 = new Pila();
            pila2.apilar(pila.desapilar());
            
            boolean only = false;
            
            if(pila.estaVacia()) only = true;
            
            pila.apilar(pila2.desapilar());
            
            return only;
        }
    }
    
}
