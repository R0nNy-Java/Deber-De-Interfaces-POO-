package com.rrparedes.clases;
import com.rrparedes.interfaces.*;

public class Ascensor implements Encendible, Viaje, Ordenable, Elevable {
    public int NumeroElevador;
    public double SopartaPero;

    public Ascensor(int numeroElevador, double sopartaPero) {
        NumeroElevador = numeroElevador;
        SopartaPero = sopartaPero;
    }


    @Override
    public void Elevar() {
        System.out.println("El acesnsor Numero: " +this.NumeroElevador + " Eleva a la Gente Por todos los Pisos");
    }

    @Override
    public void Encender() {
        System.out.println("El acesnsor Numero: " +this.NumeroElevador + " Encendido y listo");
    }


    @Override
    public void Ordenable() {
        System.out.println("El acesnsor Numero: " +this.NumeroElevador + " Ordenando el numero de Pisos");
    }

    @Override
    public void Viajar() {
        System.out.println("El acesnsor Numero: " +this.NumeroElevador + " Ascensor viajando entre pisos");

    }
}
