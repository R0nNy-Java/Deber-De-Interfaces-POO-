package com.rrparedes.clases;

import com.rrparedes.interfaces.Encendible;
import com.rrparedes.interfaces.Girable;

public class Licuadora implements Encendible, Girable {
    public String Marca;
    public double Precio;

    public Licuadora(String marca, double precio) {
        Marca = marca;
        Precio = precio;
    }

    @Override
    public void Encender() {
        System.out.println("La licuadra marca: "+this.Marca +" si Enciende");

    }

    @Override
    public void Girar() {
        System.out.println("La licuadra marca: "+this.Marca +" sus Aspas Giran Perfectamente");
    }
}
