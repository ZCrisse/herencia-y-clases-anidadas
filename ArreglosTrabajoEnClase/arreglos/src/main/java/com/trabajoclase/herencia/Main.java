package com.trabajoclase.herencia;

public class Main {
    
    public static void main (String[] args){
        Libro libro1 = new Libro("L001", "El Quijote", 
        true,200);
    libro1.mostraFichaTecnica();


    Recurso libro2 = new Libro("L002", "Cien Años de Soledad", 
    false, 300);
    libro2.mostraFichaTecnica();

    Revista revista1 = new Revista("R001", "National Geographic", 
    true, "Mensual");
    revista1.mostraFichaTecnica();
    Historieta historieta1 = new Historieta("H001", "Spider Man", true, "Semanal","Accion");
    historieta1.mostraFichaTecnica();
    historieta1.getInfo();

    Recurso.imprimir();

    Recurso Biblioteca[] = new Recurso[3];
    Biblioteca[0]=libro1;
    Biblioteca[1]= libro2;
    Biblioteca[2]=revista1;
    


    for(int i=0; i<Biblioteca.length; i++){
        Biblioteca[i].mostraFichaTecnica();
        System.out.println("\n");
    } 
}
    
    
}
