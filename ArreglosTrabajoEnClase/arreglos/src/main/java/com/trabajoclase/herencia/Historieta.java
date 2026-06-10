package com.trabajoclase.herencia;

public class Historieta extends Revista {

    private String genero;
    public Historieta(String id, String titulo, boolean disponible, String periodicidad,String genero) {
        super(id, titulo, disponible, periodicidad);
        this.genero=genero;
    }

    @Override
    public void mostraFichaTecnica() {
        super.getInfo(); //Llama a mostrarFichaTecnica() de la clase padre (Recurso)
        System.out.println("Genero: "+ genero);
    }
    
    
    

}
