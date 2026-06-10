package com.anidado;

import com.anidado.Carrito.Item;

public class Main {
    
    public static void main(String[] args){
        Carrito c1 = new Carrito();

        Item i1 = c1.new Item("Laptop", 1200.00,1);
    }
}
