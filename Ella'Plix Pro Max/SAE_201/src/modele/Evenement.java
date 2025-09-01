package modele;

import java.time.LocalDate;
import java.util.*;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Evenement {
    private Salle lieu ;  //Pas initialisé au début
    private Collection<Sponsors> sponsorsSelectionne = new ArrayList<>() ; //Pas besoin d'initialiser
    private Collection<Tache> listeTachesEvenement = new ArrayList<>() ; //Pas besoin d'initialiser
    private StringProperty nom_e = new SimpleStringProperty();
    private StringProperty saison = new SimpleStringProperty(); 
    private StringProperty prix = new SimpleStringProperty();
    private String id;
    private LocalDate date ;

    public Evenement(String n, String x, LocalDate d, String p) {
        this.nom_e.set(n);
        this.date=d;
        this.saison.set(x);
        this.prix.set(p);
        listeTachesEvenement = new ArrayList<Tache>();
        sponsorsSelectionne = new ArrayList<Sponsors>(); //pas de nombre max pour un event
    }
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    
    public String getNom() {
    	return nom_e.get();
    }
    
    public StringProperty getNomProperty() {
    	return this.nom_e;
    }
    
    public String getSaison() {
    	return saison.get();
    }
    
    public StringProperty getSaisonProperty() {
    	return this.saison;
    }
    
    public String getPrix() {
    	return prix.get();
    }
    
    public StringProperty getPrixProperty() {
    	return this.prix;
    }
    
    public LocalDate getDateEvent() {
    	return this.date;
    }
    
    public Salle getLieux() {
    	return this.lieu;
    }
    
    public Collection<Sponsors> getSponsorsSelectionne() {
    	return this.sponsorsSelectionne;
    }
    
    public Collection<Tache> getTachesEvent() {
    	return this.listeTachesEvenement;
    }
    
    private void addTache(Tache t) {
    	this.listeTachesEvenement.add(t);
    }
    
    private void delTache(Tache t) {
    	this.listeTachesEvenement.remove(t);
    }
    
    private void setLieu(Salle l) {
    	this.lieu = l;
    }
    
    private void addSponsor(Sponsors s) {
    	this.sponsorsSelectionne.add(s);
    }
    
    private void delSponsor(Sponsors s) {
    	this.sponsorsSelectionne.remove(s);
    }
    
    public void ajouterTache(Tache t) {
    	if (!this.listeTachesEvenement.contains(t)) {
    		addTache(t);
    	}
    }
    
    public void supprimerTache(Tache t) {
    	if(this.listeTachesEvenement.contains(t)) {
    		delTache(t);
    	}
    }
    
    public void choisirSalle(Salle l) {
    	if (!(this.lieu == null)) {
    		if(!this.lieu.equals(l)) {
    			setLieu(l);
    		}
    	} else {
    		setLieu(l);
    	}
    }
    
    public void ajouterSponsor(Sponsors s) {
    	if (!this.sponsorsSelectionne.contains(s)) {
    		addSponsor(s);
    	}
    }
    
    public void supprimerSponsor(Sponsors s) {
    	if (this.sponsorsSelectionne.contains(s)) {
    		delSponsor(s);
    	}
    }    
    
    public void setNom(String n) {
    	this.nom_e.set(n);
    }
    
    public void setSaison(String s) {
    	this.saison.set(s);
    }
    
    public void setDate(LocalDate d) {
    	this.date = d;
    }
    
    public void setPrix(String p) {
    	this.prix.set(p);
    }
    
    @Override
    public String toString() {
        return getNom();
    }
}