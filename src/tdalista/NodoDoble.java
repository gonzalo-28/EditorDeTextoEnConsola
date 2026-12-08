package tdalista;

public class NodoDoble<Texto> {
    // Atributos
    private Texto item;
    private NodoDoble<Texto> sgteNodo;
    private NodoDoble<Texto> antNodo;
    // Operaciones

    public NodoDoble() {
        item = null;
        sgteNodo = null;
        antNodo = null;
    }

    public NodoDoble(Texto item, NodoDoble<Texto> sgteNodo, NodoDoble<Texto> antNodo) {
        this.item = item;
        this.sgteNodo = sgteNodo;
        this.antNodo = antNodo;
    }

    public Texto getItem() {
        return item;
    }

    public void setItem(Texto item) {
        this.item = item;
    }

    public NodoDoble<Texto> getSgteNodo() {
        return sgteNodo;
    }

    public void setSgteNodo(NodoDoble<Texto> sgteNodo) {
        this.sgteNodo = sgteNodo;
    }

    public NodoDoble<Texto> getAntNodo() {
        return antNodo;
    }

    public void setAntNodo(NodoDoble<Texto> antNodo) {
        this.antNodo = antNodo;
    }
    
    
}
