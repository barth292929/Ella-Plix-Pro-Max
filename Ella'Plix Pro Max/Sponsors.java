package modele;

import javafx.beans.property.StringProperty;

class Sponsors {
    StringProperty nom ;

    public Sponsors (String n) {
        this.nom.set(n);
    }
    
    public String getNom() {
    	return nom.get();
    }
    
    public StringProperty getNomProperty() {
    	return this.nom;
    }
    
    public void afficher() {
    	System.out.println(this.nom);
    }
}