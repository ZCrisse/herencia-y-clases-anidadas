package com.trabajoclase;

import java.util.Random;

public final class Curso {
    static{
        System.out.println("Cargando clases... \n");
    }

    private final String nombre;
    private final int maxAlum;
    private final int inscritos;
    
    Random r = new Random();

    public Curso(String nombre, int inscritos) {
        this.nombre = nombre;
        this.maxAlum = r.nextInt(16)+20;

        if (inscritos > this.maxAlum) {
            System.out.println("El número de alumnos no puede exceder a [" + this.maxAlum + "]");
            this.inscritos = this.maxAlum;
        } else {
            this.inscritos = inscritos;
        }
    }

    @Override
    public String toString(){
        return "<< Curso: [" + nombre + "], Inscritos: [" + inscritos + "], Capacidad Máxima: [" + maxAlum + "] >>";
    }

}
