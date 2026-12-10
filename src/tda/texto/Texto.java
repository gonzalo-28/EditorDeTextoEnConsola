
package tda.texto;

import tda.Pila;

public class Texto implements Comparable<Texto> {
    // Atributos
    private String nombre;
    private String fechaCreacion;
    private String fechaUltimoCambio;
    private Pila<String> guardado;

    //Constructor 
    public Texto(String nombre, String fechaCreacion, String fechaUltimoCambio, Pila<String> guardado) {
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.fechaUltimoCambio = fechaUltimoCambio;
        this.guardado = guardado;
    }
    
    //Constructor vacío
    public Texto() {
        this.nombre = null;
        this.fechaCreacion = null;
        this.fechaUltimoCambio = null;
        this.guardado = null;
    }
    
    //Getter's & Setter's

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getFechaUltimoCambio() {
        return fechaUltimoCambio;
    }

    public void setFechaUltimoCambio(String fechaUltimoCambio) {
        this.fechaUltimoCambio = fechaUltimoCambio;
    }

    public Pila<String> getGuardado() {
        return guardado;
    }

    public void setGuardado(Pila<String> guardado) {
        this.guardado = guardado;
    }
    
    @Override
    public int compareTo(Texto txt) {
        return this.nombre.compareTo(txt.nombre);
        
    }
    
    public void verInfo() {
        System.out.println("Nombre: " + this.nombre 
                + "\tCreación: " + this.fechaCreacion 
                + "\tModificación: " + this.fechaUltimoCambio);
        
    }
    
    
    
    
    
}
