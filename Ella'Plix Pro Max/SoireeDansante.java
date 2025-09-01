package modele;

import java.util.*;

import javafx.beans.property.StringProperty;

class SoireeDansante extends Evenement {
    private String id_SA ;
    private StringProperty prix ;

    public SoireeDansante(String n, String x, Date d, Collection<Salle> s, Collection<Sponsors> c, String i, String p) {
        super(n, x, d, s, c);
        this.id_SA=i;
        this.prix.set(p);
    }
    
    public String getId_Gala() {
    	return this.id_SA;
    }
    
    public String getPrix() {
    	return prix.get();
    }
    
    public StringProperty getPrixProperty() {
    	return this.prix;
    }
    
    public void setPrix(String p) {
    	this.prix.set(p);
    }
}
