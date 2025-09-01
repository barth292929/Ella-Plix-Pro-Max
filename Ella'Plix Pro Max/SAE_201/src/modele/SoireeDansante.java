package modele;

import java.time.LocalDate;

public class SoireeDansante extends Evenement {
    static private int compteur=0;

    public SoireeDansante(String n, String x, LocalDate d, String p) {
        super(n, x, d, p);
        this.setId("SA" + compteur);
        compteur=compteur+1;
    }
    
}
