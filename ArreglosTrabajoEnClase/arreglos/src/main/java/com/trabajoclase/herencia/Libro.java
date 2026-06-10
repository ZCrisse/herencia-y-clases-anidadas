package com.trabajoclase.herencia;

import lombok.Getter;

public class Libro extends Recurso{

    @Getter
    private int numeroPaginas;
  

    public Libro(String id, String titulo, boolean disponible, int numeroPaginas) {
        super(id, titulo, disponible);
        this.numeroPaginas= numeroPaginas;
    }

    @Override
    public void mostraFichaTecnica() {
        super.getInfo();
        System.out.println("Numero de paginas: "+numeroPaginas);
    }
    
    
    

    
}
