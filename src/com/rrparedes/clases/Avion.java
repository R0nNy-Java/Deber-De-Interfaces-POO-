package com.rrparedes.clases;

import com.rrparedes.interfaces.Encendible;
import com.rrparedes.interfaces.Ordenable;
import com.rrparedes.interfaces.Viaje;

public class Avion implements Encendible, Viaje, Ordenable {
    public String Agencia;
    public String Horario;

    public Avion(String agencia, String horario) {
        Agencia = agencia;
        Horario = horario;
    }

    @Override
    public void Encender() {
        System.out.println("El avion de la Aerolinia: " + this.Agencia + " ha encendido para despegar");
    }

    @Override
    public void Ordenable() {
        System.out.println("El avion de la Aerolinia: " + this.Agencia + " Esta Ordenado Sus Asientos");
    }

    @Override
    public void Viajar() {
        System.out.println("El avion de la Aerolinia: " + this.Agencia + " ha comnzado el Viaje");

    }
}
