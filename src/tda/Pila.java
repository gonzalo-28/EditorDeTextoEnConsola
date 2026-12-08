package tda;

public class Pila<T> {
    // Atributos
    private Nodo<T> cima;
    
    // Operaciones
    public Pila(){
        cima = null;
    }
    // estaVacia:
    public boolean estaVacia(){
        return cima==null;
    }
    // apilar: agregar un item en la cima de la pila
    public void apilar(T item){
        Nodo<T> nuevoNodo = new Nodo(item,null);
        if (estaVacia()){
            cima = nuevoNodo;
        }else{
            nuevoNodo.setSgteNodo(cima);
            cima = nuevoNodo;
        }        
    }
    // Desapilar: extrae el item de la cima de la pila y devuelve el item
    public T desapilar(){
        if(estaVacia()){
            throw new RuntimeException("Error: Pila vacia!!!");
        }
        // La pila no esta vacia entonces podemos desapilar
        T tmp = cima.getItem();
        cima = cima.getSgteNodo();
        return tmp;
    }
    
}
