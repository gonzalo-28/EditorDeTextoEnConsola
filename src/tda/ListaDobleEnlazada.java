package tda;

import tda.texto.Texto;

public class ListaDobleEnlazada {

    // Atributos
    NodoDoble cabeza;
    NodoDoble ultimo;

    public ListaDobleEnlazada() {
        cabeza = null;
        ultimo = null;
    }

    // Operaciones
    public boolean estaVacia() {
        return cabeza == null;
    }

    // agregar: agrega un nuevo Texto en orden alfabético
    public void agregar(Texto txt) {
        NodoDoble nuevoNodo = new NodoDoble(txt, null, null);
        if (estaVacia()) {
            cabeza = nuevoNodo;
            ultimo = nuevoNodo;
        } else {
            NodoDoble aux = cabeza;
            Texto txtCom = (Texto) cabeza.getItem();
            
            //Si solo hay un Texto en la lista
            if(aux.getSgteNodo() == null) {
                if(txt.compareTo(txtCom) >= 0) {
                    cabeza.setSgteNodo(nuevoNodo);
                    nuevoNodo.setAntNodo(cabeza);
                } else {
                    cabeza.setAntNodo(nuevoNodo);
                    nuevoNodo.setSgteNodo(nuevoNodo);
                    cabeza = nuevoNodo;
                }
            }
            
            //Busqueda de un texto con mayor orden alfabético
            while(txt.compareTo(txtCom) >= 0 && aux.getSgteNodo() != null) {
                aux = aux.getSgteNodo();
                txtCom = (Texto) aux.getItem();
            }
            
            //Si llego hasta el último y no encontro un orden mayor que el alfabéticamente
            if(aux.getSgteNodo() == null) {
                ultimo.setSgteNodo(nuevoNodo);
                nuevoNodo.setAntNodo(ultimo);
                ultimo = nuevoNodo;
                
            } else {
                NodoDoble aux2 = aux.getAntNodo();
                aux.setAntNodo(nuevoNodo);
                nuevoNodo.setSgteNodo(aux);
                nuevoNodo.setAntNodo(aux2);
                aux2.setSgteNodo(nuevoNodo);
                
            }
            
        }
    }
    
    public NodoDoble getCabeza() {
        return cabeza;
    }

    // mostrar: mostrar todos los elementos de la lista en pantalla
    public void mostrar() {
        NodoDoble<Texto> aux = cabeza;
        int i = 1;
        
        while (aux != null) {
            System.out.print(i + ". ");
            i++;
            aux.getItem().verInfo();
            aux = aux.getSgteNodo();
            
        }
        System.out.println("");
    }
    
    public int longitud() {
        NodoDoble aux = cabeza;
        int cont = 0;
        while (aux != null) {
            // avanzamos nodo a nodo
            aux = aux.getSgteNodo();
            cont++;
        }
        return cont;
    }
    
    public Texto iesimo(int pos) {
        int longi = longitud();
        if (pos < 1 || pos > longi) {
            throw new RuntimeException("Error: La posicion no es valida!!");
        }
        
        if(pos<=longi/2) {
            int i = 1;
            NodoDoble<Texto> aux = cabeza;
            while (i < pos) {
                i++;
                aux = aux.getSgteNodo();
            }
            return aux.getItem();
        } else {
           NodoDoble<Texto> aux = ultimo;
           int i = longi;
           while(i > pos) {
               i--;
               aux = aux.getAntNodo();
           }
           return aux.getItem();
        }
        
    }

    public void eliminar(int pos) {
        int longi = longitud();
        if (pos < 1 || pos > longi) {
            throw new RuntimeException("Error: posicion no valida!!");
        }
        if (pos == 1) {
            if(longi == 1) {
                ultimo = null;
                cabeza = null;
            } else {
                cabeza = cabeza.getSgteNodo();
                cabeza.setAntNodo(null);
            }
            
        } else if (pos == longi) {
            ultimo = ultimo.getAntNodo();
            ultimo.setSgteNodo(null);
        } else {
            if (pos<=longi/2) {
                int i = 1;
                NodoDoble aux = cabeza;
                while (i < pos - 1) {
                    i++;
                    aux = aux.getSgteNodo();
                }
                NodoDoble aux2 = aux.getSgteNodo();
                NodoDoble aux3 = aux2.getSgteNodo();
                aux.setSgteNodo(aux3);
                aux3.setAntNodo(aux);
                
                
            } else {
                int i = longi;
                NodoDoble aux = ultimo;
                while (i > pos + 1) {
                    i--;
                    aux = aux.getAntNodo();
                }
                NodoDoble aux2 = aux.getAntNodo();
                NodoDoble aux3 = aux2.getAntNodo();
                aux.setAntNodo(aux3);
                aux3.setSgteNodo(aux);
            }
            
        }
    }

}
