package com.rrparedes.principal;
import com.rrparedes.clases.*;

public class Main {
    static void main() {
        MontaCragas FordM = new MontaCragas("Ford", 600);
        FordM.Encender();
        FordM.Viajar();
        FordM.Girar();
        FordM.Elevar();
        FordM.Ordenable();
        System.out.println("--------------------------------------------");
        Ascensor A1 = new Ascensor(1,500);
        A1.Encender();
        A1.Viajar();
        A1.Ordenable();
        A1.Elevar();
        System.out.println("--------------------------------------------");
        Avion Latam=new Avion("Latam", "Mañana");
        Latam.Encender();
        Latam.Viajar();
        Latam.Ordenable();
        System.out.println("--------------------------------------------");
        Heladera Heladera1 = new Heladera("Refri", 5);
        Heladera1.Encender();
        Heladera1.Ordenable();
        System.out.println("--------------------------------------------");
        Licuadora Home = new Licuadora("Home", 24);
        Home.Encender();
        Home.Girar();
        System.out.println("--------------------------------------------");

    }
}
