package com.anidado;

import lombok.Getter;
import lombok.Setter;

public class Carrito {
    
    public String id;


    {
        id = "CARRITO-"+System.currentTimeMillis();
    }

    public String getInstanceId(){
        return id;
    }

    class Item{
        private String nombre;
        private double precio;

        @Getter
        @Setter
        private int cantidad;
        @Getter
        @Setter
        private String detalles;


        public Item(String nombre, double precio, int cantidad){
            this.nombre = nombre;
            this.precio= precio;
            this.cantidad = cantidad;

        }
        public String getNombre(){
            return nombre;
        }

        public double  getPrecio(){
            return precio;
        }
 
        public String getId(){
            return id;
        }
        public String getInstanceId(){
            return getInstanceId();
        }
    }
}
