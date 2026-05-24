package com.rrparedes.clases;

import com.rrparedes.interfaces.Encendible;
import com.rrparedes.interfaces.Ordenable;

public class Heladera implements Encendible, Ordenable {
    public String TipodeHeladera;
    public int Tamaño;

    public Heladera(String tipodeHeladera, int tamaño) {
        TipodeHeladera = tipodeHeladera;
        Tamaño = tamaño;
    }

    @Override
    public void Encender() {
        System.out.println("La Heladera: " + this.TipodeHeladera +" Si Enciende");
    }

    @Override
    public void Ordenable() {
        System.out.println("La Heladera: " + this.TipodeHeladera + " Se ordeno Por fecha de Vencimiento");

    }
}
