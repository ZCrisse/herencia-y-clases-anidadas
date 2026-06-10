package com.trabajoclase.herencia;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;
public abstract class Recurso {
    
    @Getter
    @Setter
    private String id;
    @Getter 
    @Setter
    protected String titulo;
    @Getter 
    @Setter
    protected boolean disponible;
    @Getter 
    @Setter
    protected Map<String, String> detalles;

    public Recurso(String id, String titulo, boolean disponible){
        this.id = id;
        this.titulo = titulo;
        this.disponible = true;
  
    }



    public abstract void mostraFichaTecnica();
    
    protected void getInfo(){
        System.out.println("ID: "+ id);
        System.out.println("Título: "+titulo);
        System.out.println("Disponible: "+ (disponible? "Si":"No"));
    }

    public static void imprimir(){
        System.out.println("Imprimiendo recurso ... ");
    }
}
 