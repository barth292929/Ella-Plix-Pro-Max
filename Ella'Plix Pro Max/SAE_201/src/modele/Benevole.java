package modele;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Benevole {
    private StringProperty nom = new SimpleStringProperty();
    private StringProperty prenom = new SimpleStringProperty();
    private StringProperty contact = new SimpleStringProperty();

    public Benevole(String n, String p, String c) {
        this.nom.set(n);
        this.prenom.set(p);
        this.contact.set(c);
    }
    
    public String getNom() {
    	return nom.get();
    }

    public StringProperty getNomProperty() {
        return this.nom;
    }
    
    public String getPrenom() {
    	return prenom.get();
    }

    public StringProperty getPrenomProperty() {
        return this.prenom;
    }
    
    public String getContact() {
    	return contact.get();
    }

    public StringProperty getContactProperty() {
        return this.contact;
    }

    public void afficherBenevole() {
        System.out.println("nom : "+nom);
        System.out.println("prénom : "+prenom);
        System.out.println("contact : "+contact);
    }

    public String toString() {
        return "nom : "+nom+"\nprenom : "+prenom+"\ncontact : "+contact+"\n--------------------------------------------------";
    }
}