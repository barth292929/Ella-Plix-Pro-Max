package modele;

import java.util.*;
import javafx.beans.property.StringProperty;

class Evenement {
    Salle lieu ;  //Pas initialisé au début
    Collection<Salle> listeSallesPossibles;
    Collection<Sponsors> listeSponsorsPossibles ; //Contient tous les sponsors possibles pour un évènement
    Collection<Sponsors> sponsorsSelectionne ; //Pas besoin d'initialiser
    Collection<Tache> listeTachesEvenement ; //Pas besoin d'initialiser
    StringProperty nom_e, saison;
    Date date ;

    public Evenement(String n, String x, Date d, Collection<Salle> s, Collection<Sponsors> c) {
        this.nom_e.set(x);
        this.date=d;
        this.saison.set(x);
        listeSallesPossibles = s;
        listeSponsorsPossibles = c;
        listeTachesEvenement = new ArrayList<Tache>();
        sponsorsSelectionne = new ArrayList<Sponsors>(); //pas de nombre max pour un event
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
    
    public Date getDateEvent() {
    	return this.date;
    }
    
    public Salle getLieux() {
    	return this.lieu;
    }
    
    public Collection<Sponsors> getSponsorsPossibles(){
    	return this.listeSponsorsPossibles;
    }
    
    public Collection<Salle> getSallesPossibles() {
    	return this.listeSallesPossibles;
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
    	if (this.lieu.equals(l)) {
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
    
    public void setDate(Date d) {
    	this.date = d;
    }
    
}