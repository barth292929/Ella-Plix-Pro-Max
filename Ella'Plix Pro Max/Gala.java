package modele;

import java.util.*;

import javafx.beans.property.StringProperty;

class Gala extends Evenement {
    StringProperty  prix;
    String  id_Gala;

    public Gala(String n, String x, Date d, Collection<Salle> s, Collection<Sponsors> c, String i, String p) {
        super(n, x, d, s, c);
        this.id_Gala=i;
        this.prix.set(p);
    }
    
    public String getId_Gala() {
    	return this.id_Gala;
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