package modele;

import java.time.LocalDate;

public class Gala extends Evenement {
    private static int compteur=0;

    public Gala(String n, String x, LocalDate d, String p) {
        super(n, x, d, p);
        this.setId("Gala" + compteur);
        compteur=compteur+1;
    }
    
}