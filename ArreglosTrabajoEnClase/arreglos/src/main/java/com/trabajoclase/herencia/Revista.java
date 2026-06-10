package com.trabajoclase.herencia;

public class Revista extends Recurso{

    private String periodicidad;
    public Revista(String id, String titulo, boolean disponible, String periodicidad) {
        super(id, titulo, disponible);
        this.periodicidad= periodicidad;
    }
    
    @Override
    public void mostraFichaTecnica() {
        System.out.println("Periodicidad: "+ periodicidad);
    }

}
