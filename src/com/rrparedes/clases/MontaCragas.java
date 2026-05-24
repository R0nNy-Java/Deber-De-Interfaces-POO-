package com.rrparedes.clases;

import com.rrparedes.interfaces.*;

public class MontaCragas implements Encendible, Elevable, Girable, Ordenable, Viaje {
    public String Marca;
    public double PesoMax;

    public MontaCragas(String marca, double pesoMax) {
        Marca = marca;
        PesoMax = pesoMax;
    }

    @Override
    public void Elevar() {
        System.out.println("EL MontaCargas:" +this.Marca + " Esta Elevando Carga al camion");
    }

    @Override
    public void Encender() {
        System.out.println("EL MontaCargas:" +this.Marca + " Encendido");
    }

    @Override
    public void Girar() {
        System.out.println("EL MontaCargas:" +this.Marca + " Esta Girando Para Ingresar");

    }

    @Override
    public void Ordenable() {
        System.out.println("EL MontaCargas:" +this.Marca + " Ordena Los Prodcutos mas Pesado");

    }

    @Override
    public void Viajar() {
        System.out.println("EL MontaCargas:" +this.Marca + " Esta viajando a la otra Bodega");
    }
}
