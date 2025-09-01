package modele;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Sponsors {
    StringProperty nom = new SimpleStringProperty();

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
    
    public String toString() {
    	return this.nom.get();
    }
}