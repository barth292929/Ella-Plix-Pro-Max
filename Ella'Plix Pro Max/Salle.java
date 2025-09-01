package modele;

import javafx.beans.property.StringProperty;

class Salle {
    StringProperty nom, adresse ;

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
}