package modele;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Salle {
    StringProperty nom = new SimpleStringProperty();
    StringProperty adresse = new SimpleStringProperty();

    public Salle(String n, String a) {
        this.nom.set(n);
        this.adresse.set(a);
    }
    
    public String getNom() {
    	return nom.get();
    }
    
    public StringProperty getNomProperty() {
    	return this.nom;
    }
    
    public String getAdresse() {
    	return adresse.get();
    }
    
    public StringProperty getAdresseProperty() {
    	return this.adresse;
    }
    
    public void affiche() {
    	System.out.println("Salle : "+nom+" Adresse : "+adresse);
    }
    
    public String toString() {
    	return this.nom.get();
    }
}