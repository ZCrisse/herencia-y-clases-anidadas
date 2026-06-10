package com.trabajoclase;

public class Main {
    public static void main(String[] args) {

        
        Curso[][] sucursales = new Curso[3][];
        
        sucursales[0] = new Curso[]{
            new Curso("Matemáticas", 32),
            new Curso("Física", 20),
            new Curso("Química", 15)
        };

        sucursales[1] = new Curso[]{
            new Curso("Matemáticas", 18),
            new Curso("Física", 29),
            new Curso("Química", 23),
            new Curso("Biología", 35),
            new Curso("Historia", 22),
            new Curso("Geografía", 21)
        };

        sucursales[2] = new Curso[]{
            new Curso("Literatura", 34),
            new Curso("Artes", 33),
            new Curso("Botánica", 0),
            new Curso("Programación", 27)

        };

        String [] nombSucursales = {"Sucursal A", "Sucursal B", "Sucursal C"};
        for (int i = 0; i < sucursales.length; i++) {
            System.out.println(" --- " + nombSucursales[i] + " --- ");
            for (int j = 0; j < sucursales.length; j++) {
                System.out.println(sucursales[i][j]);
            }
            System.out.println();
        }
    }
}