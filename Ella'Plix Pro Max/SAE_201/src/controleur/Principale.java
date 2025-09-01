package controleur;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.stage.Modality;
import javafx.stage.Stage;
import modele.*;
import vue.*;

public class Principale extends Application {
	static private FenAddVolunteer fAddVolunteer;
	static private FenCreateEvent fCreateEvent;
	static private FenCreateTask fCreateTask;
	static private FenListeEvent fListeEvent;
	static private FenModifEvent fModifEvent;
	static private FenMoreInfos fMoreInfos;
	static private FenNewEvent fNewEvent;
	static private FenModifTask fModifTask;
	
	public void start(Stage f) throws Exception {
		
		Donnees.chargementDonnees();
		//initialisation des fenêtres
		fAddVolunteer = new FenAddVolunteer();
		fCreateEvent = new FenCreateEvent();
		fCreateTask = new FenCreateTask();
		fListeEvent = new FenListeEvent();
		fModifEvent = new FenModifEvent();
		fMoreInfos = new FenMoreInfos();
		fNewEvent = new FenNewEvent();
		fModifTask = new FenModifTask();
		
		fAddVolunteer.initModality(Modality.APPLICATION_MODAL);
		fCreateEvent.initModality(Modality.APPLICATION_MODAL);
		fCreateTask.initModality(Modality.APPLICATION_MODAL);
		fModifEvent.initModality(Modality.APPLICATION_MODAL);
		fMoreInfos.initModality(Modality.APPLICATION_MODAL);
		fNewEvent.initModality(Modality.APPLICATION_MODAL);
		fModifTask.initModality(Modality.APPLICATION_MODAL);
		
		fListeEvent.show();
	} 
	
	static public void main(String args[]) { 
		Application.launch(args); 
	}
	
	///////////////////////
	// gestion des fenêtres
	///////////////////////

	public static void lancerAjoutEvent() {
		fNewEvent.effacer();
	    fNewEvent.showAndWait();
	}
	
	public static void lancerCreateEvent(String n, int i) {
		fCreateEvent.effacer();
		fCreateEvent.mettreInfos(n, i);
		fNewEvent.close();
		fCreateEvent.show();
	}

	public static void lancerModifEvent(Evenement e) {
	    fModifEvent.setEvenement(e);
	    fModifEvent.show();
	}
	
	public static void lancerModifEventInfos(Evenement e) {
		fMoreInfos.close();
	    fModifEvent.setEvenement(e);
	    fModifEvent.show();
	}

	public static void lancerDetailEvent(Evenement e) {
	    fMoreInfos.setEvenement(e);
	    fMoreInfos.show();
	}
	
	public static void lancerBenevoles(int i) {
		fAddVolunteer.getSource(i);
		fAddVolunteer.show();
	}
	
	public static void lancerCreateTache(int i) {
		fCreateTask.effacer();
		fCreateTask.getSource(i);
		fCreateTask.show();
	}
	
	public static void lancerModifTache(Tache t) {
		fModifTask.setEvenement(t);
		fModifTask.show();
	}

	public static void fermerAppli() {
		System.out.println("Bye bye");
		System.exit(0);
	}
	
	public static void fermerMoreInfos() {
		fMoreInfos.close();
	}

	public static void fermerCreateEvent() {
		fCreateEvent.close();
	}

	public static void fermerNewEvent() {
		fNewEvent.close();
	}

	public static void fermerModifEvent() {
		fModifEvent.close();
	}

	public static void fermerTache() {
		fCreateTask.close();
	}
	
	public static void fermerModifTache() {
		fModifTask.close();
	}
	
	public static void fermerBenevoles() {
		fAddVolunteer.close();
	}
	
	//////////////////////////////////////////
	// gestion des données : les modifications
	//////////////////////////////////////////

	public static void ajouterGala(Gala e) {
		Donnees.ajouterGala(e);
	}
	
	public static void ajouterSA(SoireeDansante even) {
		Donnees.ajouterSA(even);
	}
	
	public static void modifierEvenement(Evenement e) {
		Donnees.modifierEvenement(e);
		fModifEvent.close();
	}

	public static void rafraichirListe() {
		fListeEvent.rafraichirListe();
	}
	
	public static void ajouterBenevoleCreaTask(Benevole e) {
		fCreateTask.ajouterBenevoleCreaTask(e);
	}
	
	public static void ajouterBenevoleModifTask(Benevole e) {
		fModifTask.ajouterBenevoleModifTask(e);
	}
	
	public static void ajouterTacheCreaEvent(Tache e) {
		fCreateEvent.ajouterTacheCreaEvent(e);
	}
	
	public static void ajouterTacheModifEvent(Tache e) {
		fModifEvent.ajouterTacheModifEvent(e);
	}
	
	//////////////////////////////////////////
	// gestion des données : les consultations
	//////////////////////////////////////////
	
	public static ObservableList<Benevole> getListeBenevoles() {
		return Donnees.getListeBenevoles();
	}

	public static void refreshTaches() {
		fCreateEvent.refreshTaches();
		fModifEvent.refreshTaches();
	}


}
